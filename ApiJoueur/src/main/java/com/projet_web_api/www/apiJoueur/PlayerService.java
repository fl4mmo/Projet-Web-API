package com.projet_web_api.www.apiJoueur;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    private final PlayerRepository repo;

    public PlayerService(PlayerRepository repo) {
        this.repo = repo;
    }

    public Player getOrCreate(String username) {
        return repo.findById(username).orElseGet(() -> repo.save(new Player(username)));
    }

    public Player getProfile(String username) {
        return getOrCreate(username);
    }

    public List<String> getMonsters(String username) {
        return getOrCreate(username).getMonsters();
    }

    public int getLevel(String username) {
        return getOrCreate(username).getLevel();
    }

    public Player gainXp(String username, int amount) {
        if (amount < 0) throw new IllegalArgumentException("xp must be >= 0");

        Player p = getOrCreate(username);
        p.setExperience(p.getExperience() + amount);
        return repo.save(p);
    }

    public Player levelUp(String username) {
        Player p = getOrCreate(username);

        if (p.getLevel() >= 50) {
            return p;
        }

        p.setLevel(p.getLevel() + 1);
        p.setExperience(0);
        p.setXpToLevelUp((int) Math.ceil(p.getXpToLevelUp() * 1.1));

        return repo.save(p);
    }

    public Player addMonster(String username, String monsterId) {
        if (monsterId == null || monsterId.isBlank()) {
            throw new IllegalArgumentException("monsterId is required");
        }

        Player p = getOrCreate(username);

        if (p.getMonsters().contains(monsterId)) {
            return p;
        }

        if (p.getMonsters().size() >= p.getMaxMonsters()) {
            throw new IllegalStateException("Monster list is full (max=" + p.getMaxMonsters() + ")");
        }

        p.getMonsters().add(monsterId);
        return repo.save(p);
    }

    public Player removeMonster(String username, String monsterId) {
        Player p = getOrCreate(username);
        p.getMonsters().remove(monsterId);
        return repo.save(p);
    }
}