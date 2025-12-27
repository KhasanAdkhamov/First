package com.khas.lesson3;

public class SimpleDotComtest {
    public static void main(String[] args) {
        SimpleDotCom dot = new SimpleDotCom();
        int[] locationCell = {2, 3, 4};
        String guess = "2";
        dot.setLocationCell(locationCell);
        dot.guess(guess);
    }
}
