package com.gatcha.monsterapi;

import com.gatcha.monsterapi.AuthClient;
import com.gatcha.monsterapi.Requests;
import com.gatcha.monsterapi.Monsters;
import com.gatcha.monsterapi.MonsterService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/monsters")


public class MonsterController {

    private final AuthClient auth;
    private final MonsterService service;

    public MonsterController(AuthClient auth, MonsterService service) {
        this.auth = auth;
        this.service = service;
    }

    private String user(String authorizationHeader) {
        String token = authorizationHeader;
        if (token != null && token.toLowerCase().startsWith("bearer ")) {
            token = token.substring("bearer ".length()).trim();
        }
        return auth.validateAndGetUsername(token);
    }

    @GetMapping("/me")
    public List<Monsters> myMonsters(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return service.myMonsters(user(authorization));
    }

    @GetMapping("/me/{monsterId}")
    public Monsters get(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                       @PathVariable String monsterId) {
        return service.getOwned(user(authorization), monsterId);
    }

    @PostMapping("/me")
    public Monsters create(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                           @RequestBody Requests.CreateMonsterFromInvocationRequest req) {
        return service.createFromInvocation(user(authorization), req);
    }

    @PostMapping("/me/{monsterId}/xp")
    public Monsters gainXp(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                          @PathVariable String monsterId,
                          @Valid @RequestBody Requests.GainXpRequest req) {
        return service.gainXp(user(authorization), monsterId, req.amount);
    }

    @PostMapping("/me/{monsterId}/skills/{index}/upgrade")
    public Monsters upgradeSkill(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                                @PathVariable String monsterId,
                                @PathVariable int index) {
        return service.upgradeSkill(user(authorization), monsterId, index);
    }
}
