package com.example.template;
import java.util.ArrayList;

public class Nerdle
{
    public ArrayList<Character> getPuzzle(String[] puzzles)
    {
        ArrayList<Character> puzzleChosen= new ArrayList<>();
        int randomPuzzle = (int) (Math.floor(Math.random() * puzzles.length));
        String puzzleString = puzzles[randomPuzzle];

        for (char a : puzzleString.toCharArray())
        {
            puzzleChosen.add(a);
        }
        return puzzleChosen;
    }

    public boolean checkCorrect(ArrayList<Character> puzzle, ArrayList<Character> user)
    {
        ArrayList<Integer> greenIndexes = new ArrayList<>();
        for (int i = 0; i < user.size(); i++)
        {
            if (user.get(i) == puzzle.get(i))
            {
                greenIndexes.add(i);
            }
        }
        return greenIndexes.size() == user.size();
    }

    public Integer[] checkColor(ArrayList<Character> puzzle, ArrayList<Character> user)
    {
        Integer[] correspondingColors = new Integer[8];
        boolean[] usedInPuzzle = new boolean[8];

        for (int i = 0; i < correspondingColors.length; i++)
        {
            correspondingColors[i] = 0;
            usedInPuzzle[i] = false;
        }

        for (int i = 0; i < user.size(); i++)
        {
            if (user.get(i) == puzzle.get(i))
            {
                correspondingColors[i] = 1;
                usedInPuzzle[i] = true;
            }
        }

        for (int i = 0; i < user.size(); i++)
        {
            if (correspondingColors[i] != 1)
            {
                for (int j = 0; j < puzzle.size(); j++)
                {
                    if (i != j && user.get(i) == puzzle.get(j) && !usedInPuzzle[j])
                    {
                        correspondingColors[i] = 2;
                        usedInPuzzle[j] = true;
                        break;
                    }
                }
            }
        }

        return correspondingColors;
    }

    public boolean validEquation(ArrayList<Character> user)
    {
        int equalIndex = -1;
        for (int i = 0; i < user.size(); i++) {
            if (user.get(i) == '=') {
                equalIndex = i;
            }
        }

        if (equalIndex == -1)
        {
            return false;
        }

        ArrayList<Integer> numbers = new ArrayList<>();
        ArrayList<Character> operations = new ArrayList<>();
        ArrayList<Character> leftOfEquals = new ArrayList<>(user.subList(0, equalIndex));

        ArrayList<Character> right = new ArrayList<>(user.subList(equalIndex + 1, user.size()));
        int userThinksAnswer = getNumberValue(right);
//        System.out.println("user input answer: "+userThinksAnswer);
        getExpression(leftOfEquals, numbers, operations);
        int actualResult = solveEquation(numbers, operations);
//        System.out.println("correct answer: "+actualResult);

        return userThinksAnswer == actualResult;

    }

    public int getNumberValue(ArrayList<Character> characterList)
    {
        int number = 0;
        for (char x : characterList)
        {
            if (Character.isDigit(x))
            {
                number = number * 10 + Character.getNumericValue(x);
            }
        }
        return number;
    }

    public void getExpression(ArrayList<Character> expression, ArrayList<Integer> numbers, ArrayList<Character> operators)
    {
        String digitString = "";

        for (char x : expression)
        {
            if (Character.isDigit(x))
            {
                digitString += x;
            }
            else
            {
                if (!digitString.isEmpty())
                {
                    int number = Integer.parseInt(digitString);
                    numbers.add(number);
                    digitString = "";
                }
                operators.add(x);
            }
        }

        if (!digitString.isEmpty())
        {
            int number = Integer.parseInt(digitString);
            numbers.add(number);
        }
    }

    public int solveEquation(ArrayList<Integer> numbers, ArrayList<Character> operations)
    {
        int result = numbers.get(0);
        for (int i = 0; i < operations.size(); i++)
        {
            char sign = operations.get(i);
            if (sign == '*' || sign == '/')
            {
                if (sign == '*')
                {
                    result = numbers.get(i) * numbers.get(i + 1);
                }
                else
                {
                    result = numbers.get(i) / numbers.get(i + 1);
                }

                numbers.set(i, result);
                numbers.remove(i + 1);
                operations.remove(i);
                i--;
            }


        }

        result = numbers.get(0);
        for (int i = 0; i < operations.size(); i++)
        {
            char sign = operations.get(i);
            if (sign == '+' || sign == '-')
            {
                if (sign == '+')
                {
                    result = numbers.get(i) + numbers.get(i + 1);
                }
                else
                {
                    result = numbers.get(i) - numbers.get(i + 1);
                }
                numbers.set(i, result);
                numbers.remove(i + 1);
                operations.remove(i);
                i--;

            }

        }
        return result;
    }

}
