package com.example.template;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import java.io.IOException;
import java.util.ArrayList;

public class HelloController
{
    @FXML
    public Label gamesWonDisplay;
    public Label avgGuessDisplay;
    public Label generalDisplay;
    public Label validDisplay;
    @FXML
    public ListView nameListView;
    @FXML
    public Button setupBtn;
    public Button checkBtn;
    public Button replayBtn;
    @FXML
    public TextField txtInput;
    public TextField txt00,txt01,txt02,txt03,txt04,txt05,txt06,txt07, txt08,txt09,txt10,txt11,txt12,txt13,txt14,txt15, txt16,txt17,txt18,txt19,txt20,txt21,txt22,txt23, txt24,txt25,txt26,txt27,txt28,txt29,txt30,txt31, txt32,txt33,txt34,txt35,txt36,txt37,txt38,txt39, txt40,txt41,txt42,txt43,txt44,txt45,txt46,txt47;
    ArrayList<TextField> row1 = new ArrayList<>();
    int rowCheck = 1;

    ArrayList<Character> userAnswer = new ArrayList<>();
    ArrayList<Character> puzzleChosen = new ArrayList<>();

    int guessesAllowed = 6;
    int totalGuesses = 0;
    int personSelected;

    String[] FullFileOfPuzzlesInArrays;
    ArrayList<Player> playersArray= new ArrayList<>();
    ArrayList<String> playerData = new ArrayList<>();

    Nerdle nerdle = new Nerdle();
    TextFile textFile = new TextFile();
    Player currentPlayer;

    @FXML
    public void initialize() throws IOException
    {
        playersArray = textFile.loadPlayerData();
        for (Player player : playersArray)
        {
            nameListView.getItems().add(player.getName());
        }
    }

    public void handleClick() throws IOException
    {
       row1.add(txt00);row1.add(txt01);row1.add(txt02);row1.add(txt03);row1.add(txt04);row1.add(txt05);row1.add(txt06);row1.add(txt07);row1.add(txt08);row1.add(txt09);row1.add(txt10);row1.add(txt11);row1.add(txt12);row1.add(txt13);row1.add(txt14);row1.add(txt15);row1.add(txt16);row1.add(txt17);row1.add(txt18);row1.add(txt19);row1.add(txt20);row1.add(txt21);row1.add(txt22);row1.add(txt23);row1.add(txt24);row1.add(txt25);row1.add(txt26);row1.add(txt27);row1.add(txt28);row1.add(txt29);row1.add(txt30);row1.add(txt31);row1.add(txt32);row1.add(txt33);row1.add(txt34);row1.add(txt35);row1.add(txt36);row1.add(txt37);row1.add(txt38);row1.add(txt39);row1.add(txt40);row1.add(txt41);row1.add(txt42);row1.add(txt43);row1.add(txt44);row1.add(txt45);row1.add(txt46);row1.add(txt47);
        FullFileOfPuzzlesInArrays = textFile.FileToArray("src/main/resources/Puzzles");
        for (String line : FullFileOfPuzzlesInArrays)
        {
            System.out.println(line);
        }
        puzzleChosen = nerdle.getPuzzle(textFile.FileToArray("src/main/resources/Puzzles"));
        System.out.println(puzzleChosen);
    }

    public void handleCheckAnswer() throws IOException
    {
        userAnswer.clear();
        for (int i = rowCheck*8-8; i < rowCheck*8; i++)
        {
            String temp = row1.get(i).getText();
            userAnswer.add(temp.charAt(0));
        }
        rowCheck++;
        System.out.println(userAnswer);

        if (!nerdle.validEquation(userAnswer))
        {
            validDisplay.setText("INVALID");
            rowCheck -= 1;
        }
        else
        {
            validDisplay.setText("VALID");
            guessesAllowed -= 1;
            totalGuesses += 1;

            for (int i = 0; i < 8; i++)
            {
                if (nerdle.checkColor(puzzleChosen,userAnswer)[i] == 1)
                {
                    row1.get((rowCheck-2) * 8 + i).setStyle("-fx-control-inner-background: #baefc3;");
                }
                else if (nerdle.checkColor(puzzleChosen,userAnswer)[i] == 2)
                {
                    row1.get((rowCheck-2) * 8 + i).setStyle("-fx-control-inner-background: #F49AC2;");
                }
                else
                {
                    row1.get((rowCheck-2) * 8 + i).setStyle("-fx-control-inner-background: #bfbaba;");
                }
            }

            if (nerdle.checkCorrect(puzzleChosen,userAnswer))
            {
                handleGameOver();
            }
            else if (guessesAllowed == 0)
            {
                currentPlayer.addGamesPlayed(1);
                handleGameOver();
            }
        }

    }

    public void handleGameOver() throws IOException
    {
        if (nerdle.checkCorrect(puzzleChosen, userAnswer))
        {
            currentPlayer.addWin();
        }
        currentPlayer.setTotalGuesses(totalGuesses);
        gamesWonDisplay.setText("Number of games won: " + currentPlayer.getGamesWon());
        avgGuessDisplay.setText("Avg num of guesses: " + currentPlayer.getAvgGuesses());
        playerData.add(currentPlayer.getName() + " " + currentPlayer.getGamesWon() + " " + currentPlayer.getAvgGuesses());
        textFile.playerDataFile(currentPlayer);
        textFile.savePlayerData(playersArray);

    }

    public void handleReplay()
    {
        for (TextField text : row1)
        {
            if (!text.getText().isEmpty())
            {
                text.setStyle("-fx-inner-background: #FFFFFF;");
            }
            text.clear();
        }
        guessesAllowed = 6;
        rowCheck = 1;
    }

    public void handleSignIn()
    {
        boolean alreadyThere = false;
        String name = txtInput.getText();
        for (Player player : playersArray) {
            if (player.getName().equals(name)) {
                alreadyThere = true;
                currentPlayer = player;
                break;
            }
        }
        if (alreadyThere)
        {
            generalDisplay.setText("Welcome Back!");
        }
        else
        {
            totalGuesses = 0;
            Player newPlayer = new Player(name, 0, 0, 0);
            playersArray.add(newPlayer);
            currentPlayer = newPlayer;
            nameListView.getItems().add(newPlayer.getName());
        }
    }

    public void handleClickedName()
    {
        personSelected = nameListView.getSelectionModel().getSelectedIndex();
        generalDisplay.setText("Games Won: " + playersArray.get(personSelected).getGamesWon() + " / Avg Guesses: " + playersArray.get(personSelected).getAvgGuesses());
    }
}