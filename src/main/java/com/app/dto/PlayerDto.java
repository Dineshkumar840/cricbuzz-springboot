package com.app.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class PlayerDto {

    @NotBlank(message = "Player name is required")
    private String playerName;

    @NotBlank(message = "Role is required")
    private String role;

    @Min(value = 0, message = "Runs cannot be negative")
    private int runs;

    @Min(value = 0, message = "Wickets cannot be negative")
    private int wickets;

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getRuns() {
        return runs;
    }

    public void setRuns(int runs) {
        this.runs = runs;
    }

    public int getWickets() {
        return wickets;
    }

    public void setWickets(int wickets) {
        this.wickets = wickets;
    }
}