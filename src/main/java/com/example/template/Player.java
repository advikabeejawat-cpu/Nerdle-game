package com.example.template;

public class Player
{
    String playerName;
    int gamesWon;
    int totalGuesses;
    int gamesPlayed;
    int avgGuesses;

    public Player(String name, int gamesWon, int totalGuesses, int gamesPlayed)
    {
        this.playerName = name;
        this.gamesWon = gamesWon;
        this.totalGuesses = totalGuesses;
        this.gamesPlayed = gamesPlayed;
    }

    public String getName()
    {
        return playerName;
    }

    public int getGamesWon()
    {
        return gamesWon;
    }


    public int getAvgGuesses()
    {
        if (gamesPlayed == 0)
            return 0;
        return totalGuesses / gamesPlayed;
    }

    public int setTotalGuesses(int amt)
    {
        return totalGuesses = amt;
    }

    public void addWin()
    {
        gamesWon += 1;
        gamesPlayed += 1;
    }

    public void addGamesPlayed(int amt)
    {
        gamesPlayed += amt;
    }

}

