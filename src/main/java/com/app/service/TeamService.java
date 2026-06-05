package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.dto.TeamDto;
import com.app.entity.Team;
import com.app.exception.TeamNotFoundException;
import com.app.repository.TeamRepository;

@Service
public class TeamService {

    @Autowired
    private TeamRepository repo;
    public Team getTopTeam() {

        return repo.findTopByOrderByPointsDesc();
    }
    public TeamDto saveTeam(TeamDto dto) {

        Team team = new Team();

        team.setTeamName(dto.getTeamName());
        team.setCaptain(dto.getCaptain());
        team.setMatches(dto.getMatches());
        team.setWins(dto.getWins());
        team.setPoints(dto.getPoints());

        Team savedTeam = repo.save(team);

        TeamDto response = new TeamDto();

        response.setTeamName(savedTeam.getTeamName());
        response.setCaptain(savedTeam.getCaptain());
        response.setMatches(savedTeam.getMatches());
        response.setWins(savedTeam.getWins());
        response.setPoints(savedTeam.getPoints());

        return response;
    }

    public List<Team> getTeams() {

        return repo.findAll();
    }

    public Team getTeamById(int id) {

        return repo.findById(id)
                .orElseThrow(() ->
                    new TeamNotFoundException("Team not found with id : " + id));
    }

    public Team updateTeam(int id, Team updatedTeam) {

        Team team = repo.findById(id).orElse(null);

        if (team != null) {

            team.setTeamName(updatedTeam.getTeamName());
            team.setCaptain(updatedTeam.getCaptain());
            team.setMatches(updatedTeam.getMatches());
            team.setWins(updatedTeam.getWins());
            team.setPoints(updatedTeam.getPoints());

            return repo.save(team);
        }

        return null;
    }

    public String deleteTeam(int id) {

        repo.deleteById(id);

        return "Team Deleted";
    }
}