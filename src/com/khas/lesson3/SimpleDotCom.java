package com.khas.lesson3;

public class SimpleDotCom {

    int [] locationCell;
    int numofHits = 0;

    public void setLocationCell(int[] locationCell) {
        this.locationCell = locationCell;
    }

    public String guess(String guess) {
        int guessClient = Integer.parseInt(guess);
        String result = "мимо";
        for (int cell : locationCell) {
            if (guessClient == cell) {
                result = "попал";
                numofHits++;
                break;
            }
        }
            if (numofHits == locationCell.length) {
                result = "потопил";
            }
            System.out.println(result);
            return result;
        }
    }
