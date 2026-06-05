package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.app.dto.PlayerDto;
import com.app.entity.Player;
import com.app.entity.Team;
import com.app.service.PlayerService;

import jakarta.validation.Valid;

@RestController
public class PlayerController {

    @Autowired
    private PlayerService service;
    @GetMapping("/player/top-wicket-taker")
    public Player getTopWicketTaker() {
        return service.getTopWicketTaker();
    
    }
    @PostMapping("/player")
    public PlayerDto savePlayer(@Valid @RequestBody PlayerDto dto) {
        return service.savePlayer(dto);
    }
    @GetMapping("/team/{teamId}/total-wickets")
    public int getTotalWicketsByTeamId(@PathVariable int teamId) {

        return service.getTotalWicketsByTeamId(teamId);
    }
    @GetMapping("/player/{id}/team")
    public Team getTeamByPlayerId(@PathVariable int id) {

        return service.getTeamByPlayerId(id);
    }
    @GetMapping("/team/{teamId}/players")
    public List<Player> getPlayersByTeamId(@PathVariable int teamId) {

        return service.getPlayersByTeamId(teamId);
    }
    @GetMapping("/team/{teamId}/total-runs")
    public Integer getTotalRunsByTeam(@PathVariable int teamId) {
        return service.getTotalRunsByTeam(teamId);
    }
    @GetMapping("/player/top-scorer")
    public Player getTopScorer() {
        return service.getTopScorer();
    }
    @GetMapping("/player/search/{name}")
    public List<Player> searchPlayer(@PathVariable String name) {
        return service.searchPlayer(name);
    }
  
    @GetMapping("/players")
    public List<Player> getPlayers() {
        return service.getPlayers();
    }

    @GetMapping("/player/{id}")
    public Player getPlayerById(@PathVariable int id) {
        return service.getPlayerById(id);
    }

    @PutMapping("/player/{id}")
    public Player updatePlayer(@PathVariable int id,
                               @RequestBody Player player) {
        return service.updatePlayer(id, player);
    }

    @DeleteMapping("/player/{id}")
    public String deletePlayer(@PathVariable int id) {
        return service.deletePlayer(id);
    }
}
