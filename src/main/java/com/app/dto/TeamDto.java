package com.app.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class TeamDto {

    @NotBlank(message = "Team name is required")
    private String teamName;

    @NotBlank(message = "Captain name is required")
    private String captain;

    @Min(value = 0, message = "Matches cannot be negative")
    private int matches;

    @Min(value = 0, message = "Wins cannot be negative")
    private int wins;

    @Min(value = 0, message = "Points cannot be negative")
    private int points;

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getCaptain() {
        return captain;
    }

    public void setCaptain(String captain) {
        this.captain = captain;
    }

    public int getMatches() {
        return matches;
    }

    public void setMatches(int matches) {
        this.matches = matches;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}