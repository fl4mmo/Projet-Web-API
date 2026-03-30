package ApiInvocation;

import ApiInvocation.MonstersClient;
import ApiInvocation.PlayersClient;
import ApiInvocation.InvocationCatalogEntry;
import ApiInvocation.InvocationRecord;
import ApiInvocation.InvocationStatus;
import ApiInvocation.CatalogRepository;
import ApiInvocation.OutboxRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Random;

@Service
public class InvocationService {

    private final CatalogRepository catalogRepo;
    private final OutboxRepository outboxRepo;
    private final MonstersClient monstersClient;
    private final PlayersClient playersClient;

    private final Random rng = new Random();

    public InvocationService(CatalogRepository catalogRepo,
                             OutboxRepository outboxRepo,
                             MonstersClient monstersClient,
                             PlayersClient playersClient) {
        this.catalogRepo = catalogRepo;
        this.outboxRepo = outboxRepo;
        this.monstersClient = monstersClient;
        this.playersClient = playersClient;
    }

    public InvocationRecord invoke(String owner, String authHeader) {
        List<InvocationCatalogEntry> all = catalogRepo.findAll();
        if (all.isEmpty()) throw new IllegalStateException("Catalog is empty");

        InvocationCatalogEntry picked = pickWeighted(all);

        // 1) écrire dans tampon (PICKED)
        InvocationRecord rec = new InvocationRecord();
        rec.setOwner(owner);
        rec.setStatus(InvocationStatus.PICKED);
        rec.setTemplateId(picked.getId());
        rec.setSnapshot(picked);
        rec.setUpdatedAt(Instant.now());
        rec = outboxRepo.save(rec);

        // 2) step Monsters
        try {
            String monsterId = monstersClient.createMonster(authHeader, picked);
            rec.setCreatedMonsterId(monsterId);
            rec.setStatus(InvocationStatus.MONSTER_CREATED);
            rec.setUpdatedAt(Instant.now());
            rec = outboxRepo.save(rec);
        } catch (RuntimeException e) {
            rec.setStatus(InvocationStatus.ERROR);
            rec.setLastError("MONSTERS_STEP: " + e.getMessage());
            rec.setUpdatedAt(Instant.now());
            outboxRepo.save(rec);
            return rec; // on renvoie l'état tampon, replay possible
        }

        // 3) step Players
        try {
            playersClient.addMonsterToPlayer(authHeader, rec.getCreatedMonsterId());
            rec.setStatus(InvocationStatus.PLAYER_UPDATED);
            rec.setUpdatedAt(Instant.now());
            rec = outboxRepo.save(rec);
        } catch (RuntimeException e) {
            rec.setStatus(InvocationStatus.ERROR);
            rec.setLastError("PLAYERS_STEP: " + e.getMessage());
            rec.setUpdatedAt(Instant.now());
            outboxRepo.save(rec);
            return rec;
        }

        // 4) completed
        rec.setStatus(InvocationStatus.COMPLETED);
        rec.setUpdatedAt(Instant.now());
        return outboxRepo.save(rec);
    }

    /** Replay : rejoue ce qui manque (idempotent) */
    public int replayAll() {
        List<InvocationRecord> pending = outboxRepo.findByStatusIn(
                List.of(InvocationStatus.PICKED, InvocationStatus.MONSTER_CREATED,
                        InvocationStatus.PLAYER_UPDATED, InvocationStatus.ERROR)
        );

        int replayed = 0;
        for (InvocationRecord rec : pending) {
            boolean changed = replayOne(rec);
            if (changed) replayed++;
        }
        return replayed;
    }

    private boolean replayOne(InvocationRecord rec) {
        // Ici, pas de token utilisateur stocké dans outbox (sécurité).
        // Donc on ne peut rejouer QUE si tu appelles /invocations/replay avec un token admin
        // OU si tu stockes un "service token" interne (souvent autorisé en TP).
        //
        // Pour rester simple : on prévoit un replay qui nécessite un authHeader fourni au moment du replay.
        // => Voir controller plus bas: /invocations/replay avec header Authorization.
        return false;
    }

    /** Tirage pondéré */
    public InvocationCatalogEntry pickWeighted(List<InvocationCatalogEntry> items) {
        double total = items.stream().mapToDouble(InvocationCatalogEntry::getLootRate).sum();
        if (total <= 0) throw new IllegalStateException("Total lootRate <= 0");

        double r = rng.nextDouble() * total;
        double acc = 0.0;
        for (InvocationCatalogEntry e : items) {
            acc += e.getLootRate();
            if (r < acc) return e;
        }
        return items.get(items.size() - 1);
    }

    public List<InvocationRecord> history(String owner) {
        return outboxRepo.findByOwnerOrderByCreatedAtDesc(owner);
    }
    public int replayMine(String owner, String authHeader) {
        List<InvocationRecord> pending = outboxRepo.findByOwnerOrderByCreatedAtDesc(owner)
                .stream()
                .filter(r -> r.getStatus() != InvocationStatus.COMPLETED)
                .toList();

        int done = 0;
        for (InvocationRecord rec : pending) {
            boolean progressed = false;

            // si pas de monsterId => refaire appel Monstres
            if (rec.getCreatedMonsterId() == null) {
                try {
                    String monsterId = monstersClient.createMonster(authHeader, rec.getSnapshot());
                    rec.setCreatedMonsterId(monsterId);
                    rec.setStatus(InvocationStatus.MONSTER_CREATED);
                    progressed = true;
                } catch (RuntimeException e) {
                    rec.setStatus(InvocationStatus.ERROR);
                    rec.setLastError("MONSTERS_STEP: " + e.getMessage());
                    outboxRepo.save(rec);
                    continue;
                }
            }

            // si monsterId présent mais pas completed => refaire appel Joueur
            try {
                playersClient.addMonsterToPlayer(authHeader, rec.getCreatedMonsterId());
                rec.setStatus(InvocationStatus.COMPLETED);
                progressed = true;
            } catch (RuntimeException e) {
                rec.setStatus(InvocationStatus.ERROR);
                rec.setLastError("PLAYERS_STEP: " + e.getMessage());
            }

            rec.setUpdatedAt(Instant.now());
            outboxRepo.save(rec);
            if (progressed) done++;
        }
        return done;
    }
}