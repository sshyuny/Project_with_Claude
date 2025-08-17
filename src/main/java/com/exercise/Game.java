package com.exercise;

public class Game {
    
    public static GameResult judge(Choice player1Choice, Choice player2Choice) {
        if (player1Choice == player2Choice) {
            return GameResult.DRAW;
        }
        return null;
    }
}