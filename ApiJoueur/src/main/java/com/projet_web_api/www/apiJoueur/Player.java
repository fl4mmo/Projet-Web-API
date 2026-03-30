package com.projet_web_api.www.apiJoueur;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

@Document("players")
public class Player {

    @Id
    private String id;
    private String login;
    private int level;
    private int experience;
    private int xpToLevelUp;
    private List<String> monsters = new ArrayList<>();

    public Player() {
    }

    public Player(String login) {
        this.id = login;
        this.login = login;
        this.level = 0;
        this.experience = 50;
        this.xpToLevelUp = 50;
        this.monsters = new ArrayList<>();
    }

    public int getMaxMonsters() {
        return 10 + level;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    public int getXpToLevelUp() { return xpToLevelUp; }
    public void setXpToLevelUp(int xpToLevelUp) { this.xpToLevelUp = xpToLevelUp; }

    public List<String> getMonsters() { return monsters; }
    public void setMonsters(List<String> monsters) { this.monsters = monsters; }
}
