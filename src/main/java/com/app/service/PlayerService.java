package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dto.PlayerDto;
import com.app.entity.Player;
import com.app.entity.Team;
import com.app.repository.PlayerRepository;
import com.app.exception.PlayerNotFoundException;
@Service
public class PlayerService {

    @Autowired
    private PlayerRepository repo;
    
    public int getTotalWicketsByTeamId(int teamId) {

        List<Player> players = repo.findAll();

        int totalWickets = 0;

        for(Player player : players) {

            if(player.getTeam() != null &&
               player.getTeam().getId() == teamId) {

                totalWickets += player.getWickets();
            }
        }

        return totalWickets;
    }
    
    public List<Player> getPlayersByTeamId(int teamId) {

        return repo.findByTeamId(teamId);
    }
    public Team getTeamByPlayerId(int playerId) {

        Player player = repo.findById(playerId).orElse(null);

        if(player != null) {
            return player.getTeam();
        }

        return null;
    }
    public Integer getTotalRunsByTeam(int teamId) {
        return repo.getTotalRunsByTeam(teamId);
    }
    public Player getTopScorer() {
        return repo.findTopByOrderByRunsDesc();
    }

    public Player getTopWicketTaker() {
        return repo.findTopByOrderByWicketsDesc();
    
}
    public List<Player> searchPlayer(String name) {
        return repo.findByPlayerNameContaining(name);
    }
    // SAVE
    public PlayerDto savePlayer(PlayerDto dto) {

        Player player = new Player();

        player.setPlayerName(dto.getPlayerName());
        player.setRole(dto.getRole());
        player.setRuns(dto.getRuns());
        player.setWickets(dto.getWickets());

        Player savedPlayer = repo.save(player);

        PlayerDto response = new PlayerDto();

        response.setPlayerName(savedPlayer.getPlayerName());
        response.setRole(savedPlayer.getRole());
        response.setRuns(savedPlayer.getRuns());
        response.setWickets(savedPlayer.getWickets());

        return response;
    }

    // GET ALL
    public List<Player> getPlayers() {
        return repo.findAll();
    }

    // GET BY ID
    public Player getPlayerById(int id) {

        return repo.findById(id)
                .orElseThrow(() ->
                    new PlayerNotFoundException(
                        "Player not found with id : " + id));
    }
    

    // UPDATE
    public Player updatePlayer(int id, Player updatedPlayer) {

        Player player = repo.findById(id).orElse(null);

        if (player != null) {

            player.setPlayerName(updatedPlayer.getPlayerName());
            player.setRole(updatedPlayer.getRole());
            player.setRuns(updatedPlayer.getRuns());
            player.setWickets(updatedPlayer.getWickets());

            return repo.save(player);
        }

        return null;
    }

    // DELETE
    public String deletePlayer(int id) {

        repo.deleteById(id);

        return "Player Deleted Successfully";
    }
}