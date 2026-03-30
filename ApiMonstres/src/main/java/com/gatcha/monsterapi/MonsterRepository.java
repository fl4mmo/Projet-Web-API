package com.gatcha.monsterapi;

import com.gatcha.monsterapi.Monsters;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface MonsterRepository extends MongoRepository<Monsters, String> {
    List<Monsters> findByOwner(String owner);
}