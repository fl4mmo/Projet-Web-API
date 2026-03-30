package com.projet_web_api.www;

import com.projet_web_api.www.apiJoueur.Player;
import com.projet_web_api.www.apiJoueur.PlayerRepository;
import com.projet_web_api.www.apiJoueur.PlayerService;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlayerServiceTest {

    @Test
    void getOrCreate_shouldCreatePlayer_whenMissing() {
        PlayerRepository repo = mock(PlayerRepository.class);
        when(repo.findById("alice")).thenReturn(Optional.empty());
        when(repo.save(any(Player.class))).thenAnswer(inv -> inv.getArgument(0));

        PlayerService service = new PlayerService(repo);
        Player player = service.getOrCreate("alice");

        assertEquals("alice", player.getLogin());
        verify(repo).save(any(Player.class));
    }

    @Test
    void addMonster_shouldAddMonster() {
        PlayerRepository repo = mock(PlayerRepository.class);
        Player p = new Player("alice");

        when(repo.findById("alice")).thenReturn(Optional.of(p));
        when(repo.save(any(Player.class))).thenAnswer(inv -> inv.getArgument(0));

        PlayerService service = new PlayerService(repo);
        Player result = service.addMonster("alice", "monster-1");

        assertTrue(result.getMonsters().contains("monster-1"));
    }
}