package com.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.app.entity.Player;

public interface PlayerRepository extends JpaRepository<Player, Integer> {

	   List<Player> findByPlayerNameContaining(String name);
	   Player findTopByOrderByRunsDesc();
	   Player findTopByOrderByWicketsDesc();
    
	   @Query("SELECT SUM(p.runs) FROM Player p WHERE p.team.id = ?1")
	   Integer getTotalRunsByTeam(int teamId);
	   List<Player> findByTeamId(int teamId);
}