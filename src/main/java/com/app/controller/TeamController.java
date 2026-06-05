package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.app.entity.Team;
import com.app.service.TeamService;
import com.app.dto.TeamDto;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;

@RestController
public class TeamController {

	@Autowired
	private TeamService service;
	@GetMapping("/team/top-team")
	public Team getTopTeam() {

	    return service.getTopTeam();
	}
    @GetMapping("/")
    public String home() {
        return "Spring Boot Working";
    }

    @PostMapping("/team")
    public ResponseEntity<TeamDto> saveTeam(
            @Valid @RequestBody TeamDto dto) {

        return ResponseEntity.ok(service.saveTeam(dto));
    }
    @GetMapping("/teams")
    public List<Team> getTeams() {

    	return service.getTeams();
    }

    @GetMapping("/team/{id}")
    public Team getTeamById(@PathVariable int id) {

    	return service.getTeamById(id);
    }
    @PutMapping("/team/{id}")
    public Team updateTeam(@PathVariable int id,
                           @RequestBody Team updatedTeam) {

        return service.updateTeam(id, updatedTeam);
    }
    @DeleteMapping("/team/{id}")
    public String deleteTeam(@PathVariable int id) {

    	return service.deleteTeam(id);
    }
}