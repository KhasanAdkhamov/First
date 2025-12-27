package com.khas.lesson1;

/**
 * Текст, который нужно вывести:
 * &java DooBee DooBeeDooBeeDo
 */
public class PracticeWhile {
    public static void main(String[] args) {
        int x = 1;
        while (x < 3) {
            System.out.print("Doo");
            System.out.print("Bee");
            x++;
        }
        if (x == 3) {
            System.out.print("Do");
        }
    }
}
