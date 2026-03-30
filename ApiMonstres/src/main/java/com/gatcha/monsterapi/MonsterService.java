package com.gatcha.monsterapi;

import com.gatcha.monsterapi.*;
import com.gatcha.monsterapi.MonsterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class MonsterService {

    private final MonsterRepository repo;
    private final Random rng = new Random();

    public MonsterService(MonsterRepository repo) {
        this.repo = repo;
    }

    public List<Monsters> myMonsters(String owner) {
        return repo.findByOwner(owner);
    }

    public Monsters getOwned(String owner, String monsterId) {
        Monsters m = repo.findById(monsterId).orElseThrow(() -> new NotFound("Monster not found"));
        if (!owner.equals(m.getOwner())) throw new Forbidden("Not your monster");
        return m;
    }

    public Monsters createFromInvocation(String owner, Requests.CreateMonsterFromInvocationRequest req) {
        if (req == null) {
            throw new IllegalArgumentException("request body is required");
        }
        if (req.skills == null || req.skills.size() != 3) {
            throw new IllegalArgumentException("monster must contain exactly 3 skills");
        }

        Monsters m = new Monsters();
        m.setOwner(owner);
        m.setElement(req.element);
        m.setLevel(1);
        m.setXp(0);
        m.setXpToLevelUp(50);
        m.setSkillPoints(0);

        m.setHp(req.hp);
        m.setAtk(req.atk);
        m.setDef(req.def);
        m.setVit(req.vit);
        m.setSkills(req.skills);

        return repo.save(m);
    }

    public Monsters gainXp(String owner, String monsterId, int amount) {
        if (amount < 0) throw new IllegalArgumentException("amount must be >= 0");
        Monsters m = getOwned(owner, monsterId);

        m.setXp(m.getXp() + amount);

        // Auto level up tant que possible
        while (m.getLevel() < 50 && m.getXp() >= m.getXpToLevelUp()) {
            m.setXp(m.getXp() - m.getXpToLevelUp());
            levelUpOnce(m);
        }

        return repo.save(m);
    }

    public Monsters upgradeSkill(String owner, String monsterId, int index) {
        Monsters m = getOwned(owner, monsterId);

        if (index < 0 || index > 2) throw new IllegalArgumentException("Skill index must be 0..2");
        if (m.getSkillPoints() <= 0) throw new IllegalStateException("No skill points available");

        Skill s = m.getSkills().get(index);
        if (s.getUpgradeLevel() >= s.getUpgradeMax()) {
            throw new IllegalStateException("Skill already at max upgrade");
        }

        m.setSkillPoints(m.getSkillPoints() - 1);

        // Upgrade
        s.setUpgradeLevel(s.getUpgradeLevel() + 1);
        s.setBaseDamage((int) Math.ceil(s.getBaseDamage() * 1.10));
        s.setScalingRatio(s.getScalingRatio() + 0.05);

        // Exemple : tous les 2 upgrades, -1 cooldown (min 1)
        if (s.getUpgradeLevel() % 2 == 0) {
            s.setCooldown(Math.max(1, s.getCooldown() - 1));
        }

        return repo.save(m);
    }

    private void levelUpOnce(Monsters m) {
        m.setLevel(m.getLevel() + 1);

        // augmente stats
        m.setHp(m.getHp() + 15);
        m.setAtk(m.getAtk() + 3);
        m.setDef(m.getDef() + 3);
        m.setVit(m.getVit() + 1);

        // +1 point de compétence
        m.setSkillPoints(m.getSkillPoints() + 1);

        // seuil suivant
        int next = (int) Math.ceil(m.getXpToLevelUp() * 1.1);
        m.setXpToLevelUp(next);
    }

    private ElementType randomElement() {
        int x = rng.nextInt(3);
        return x == 0 ? ElementType.FIRE : (x == 1 ? ElementType.WATER : ElementType.WIND);
    }

    private Skill defaultSkill1() {
        Skill s = new Skill();
        s.setBaseDamage(40);
        s.setScalingStat(ScalingStat.ATK);
        s.setScalingRatio(0.30);
        s.setCooldown(3);
        s.setUpgradeLevel(0);
        s.setUpgradeMax(5);
        return s;
    }

    private Skill defaultSkill2() {
        Skill s = new Skill();
        s.setBaseDamage(30);
        s.setScalingStat(ScalingStat.SPEED);
        s.setScalingRatio(0.20);
        s.setCooldown(2);
        s.setUpgradeLevel(0);
        s.setUpgradeMax(5);
        return s;
    }

    private Skill defaultSkill3() {
        Skill s = new Skill();
        s.setBaseDamage(60);
        s.setScalingStat(ScalingStat.HP);
        s.setScalingRatio(0.10);
        s.setCooldown(5);
        s.setUpgradeLevel(0);
        s.setUpgradeMax(5);
        return s;
    }



    public static class NotFound extends RuntimeException { public NotFound(String m){super(m);} }
    public static class Forbidden extends RuntimeException { public Forbidden(String m){super(m);} }
}
