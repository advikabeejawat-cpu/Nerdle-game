package com.example.template;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class TextFile {

    public String[] FileToArray(String filePath) throws FileNotFoundException
    {
        ArrayList<String> lines = new ArrayList<>();
        Scanner scanner = new Scanner(new FileReader(filePath));
        while (scanner.hasNextLine())
        {
            String line = scanner.nextLine();
            lines.add(line);
        }
        scanner.close();
        return lines.toArray(new String[0]);
    }

    public void playerDataFile(Player currentPlayer) throws IOException
    {
        String filePath = "src/main/resources/Player Data";
        ArrayList<String> existingData = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null)
        {
            existingData.add(line);
        }

        boolean playerThere = false;
        for (int i = 0; i < existingData.size(); i++)
        {
            String[] parts = existingData.get(i).split(" ");
            if (parts[0].equals(currentPlayer.getName())) {
                playerThere = true;
                existingData.set(i, currentPlayer.getName() + " " + currentPlayer.getGamesWon() + " " + currentPlayer.getAvgGuesses());
            }
        }

        if (!playerThere)
        {
            existingData.add(currentPlayer.getName() + " " + currentPlayer.getGamesWon() + " " + currentPlayer.getAvgGuesses());
        }

        PrintWriter printWriter = new PrintWriter(filePath);
        for (String data : existingData)
        {
            printWriter.println(data);
        }
    }

    public void savePlayerData(ArrayList<Player> players) throws IOException
    {
        String filePath = "src/main/resources/Player Data";
        ArrayList<String> playerData = new ArrayList<>();

        for (Player player : players)
        {
            playerData.add(player.getName() + " " + player.getGamesWon() + " " + player.getAvgGuesses());
        }

        PrintWriter printWriter = new PrintWriter(filePath);
        for (String data : playerData) {
            printWriter.println(data);
        }
        printWriter.close();
    }

    public ArrayList<Player> loadPlayerData() throws IOException
    {
        String filePath = "src/main/resources/Player Data";
        ArrayList<Player> playersList = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(filePath));
        String line;
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(" ");
            Player player = new Player("", 0, 0, 0);
            player.playerName = parts[0];
            player.gamesWon = Integer.parseInt(parts[1]);
            player.avgGuesses = Integer.parseInt(parts[2]);
            playersList.add(player);
        }

        return playersList;
    }

}
