package com.projet_web_api.www.apiJoueur;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Monsterlist {
    private String idMonster;


    Monsterlist monster = new Monsterlist();
    public void addMonster(String idMonster){
        monster.addMonster(idMonster);
    }


    public void removeMonster(String idMonster){
        monster.removeMonster(idMonster);
    }
}
