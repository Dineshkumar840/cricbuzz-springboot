package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Team;

public interface TeamRepository extends JpaRepository<Team, Integer> {



	    Team findTopByOrderByPointsDesc();

	}
