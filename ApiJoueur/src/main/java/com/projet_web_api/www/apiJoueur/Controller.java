package com.projet_web_api.www.apiJoueur;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/joueur")
public class Controller {

    private final PlayerService service;
    private final AuthClient authClient;

    public Controller(PlayerService service, AuthClient authClient) {
        this.service = service;
        this.authClient = authClient;
    }

    private String usernameFrom(String authorization) {
        return authClient.validateAndGetUsername(authorization);
    }

    @GetMapping("/me")
    public Player getProfile(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return service.getProfile(usernameFrom(authorization));
    }

    @GetMapping("/me/monsters")
    public List<String> getMonstres(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return service.getMonsters(usernameFrom(authorization));
    }

    @GetMapping("/me/level")
    public Map<String, Integer> getLevel(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return Map.of("level", service.getLevel(usernameFrom(authorization)));
    }

    @PostMapping("/me/xp")
    public Player gainXp(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                         @RequestBody GainXP req) {
        return service.gainXp(usernameFrom(authorization), req.getXp());
    }

    @PostMapping("/me/level-up")
    public Player levelUp(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization) {
        return service.levelUp(usernameFrom(authorization));
    }

    @PostMapping("/me/monsters")
    public Player addMonster(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                             @RequestBody AddMonsterRequest req) {
        return service.addMonster(usernameFrom(authorization), req.getMonsterId());
    }

    @DeleteMapping("/me/monsters/{monsterId}")
    public Player removeMonster(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorization,
                                @PathVariable String monsterId) {
        return service.removeMonster(usernameFrom(authorization), monsterId);
    }
}