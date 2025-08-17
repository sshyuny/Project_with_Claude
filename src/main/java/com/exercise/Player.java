package com.exercise;

public class Player {
    private String name;
    private Choice choice;
    
    public Player(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be null or empty");
        }
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    public void setChoice(Choice choice) {
        this.choice = choice;
    }
    
    public Choice getChoice() {
        return choice;
    }
}