package com.gatcha.monsterapi;

import jakarta.validation.constraints.Min;
import java.util.List;

public class Requests {

    public static class CreateMonsterFromInvocationRequest {
        public ElementType element;
        public int hp;
        public int atk;
        public int def;
        public int vit;
        public List<Skill> skills;
    }

    public static class GainXpRequest {
        @Min(0)
        public int amount;
    }
}
