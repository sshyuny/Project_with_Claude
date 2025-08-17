package com.exercise;

public class Game {
    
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