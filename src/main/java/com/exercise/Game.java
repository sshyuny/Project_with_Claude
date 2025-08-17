package com.exercise;

public class Game {
    
    private Player player1;
    private Player player2;
    
    public Game(Player player1, Player player2) {
        if (player1 == null || player2 == null) {
            throw new IllegalArgumentException("Players cannot be null");
        }
        this.player1 = player1;
        this.player2 = player2;
    }
    
    public Player getPlayer1() {
        return player1;
    }
    
    public Player getPlayer2() {
        return player2;
    }
    
    public GameResult judge() {
        return judge(player1.getChoice(), player2.getChoice());
    }
    
    public static GameResult judge(Choice player1Choice, Choice player2Choice) {
        if (player1Choice == null || player2Choice == null) {
            throw new IllegalArgumentException("Player choices cannot be null");
        }
        
        if (player1Choice == player2Choice) {
            return GameResult.DRAW;
        }
        
        if ((player1Choice == Choice.ROCK && player2Choice == Choice.SCISSORS) ||
            (player1Choice == Choice.PAPER && player2Choice == Choice.ROCK) ||
            (player1Choice == Choice.SCISSORS && player2Choice == Choice.PAPER)) {
            return GameResult.PLAYER1_WIN;
        }
        
        return GameResult.PLAYER2_WIN;
    }
}