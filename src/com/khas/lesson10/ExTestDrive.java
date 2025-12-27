package com.khas.lesson10;

public class ExTestDrive {
    public static void main(String[] args) {
        String test = "no";
        try {
            System.out.print("t");
            doRisky(test);
            System.out.print("r");
            System.out.print("o");
        } catch (MyEx ex) {
            System.out.print("a");
        } finally {
            System.out.print("w");
        }
        System.out.println("s");
    }

    public static void doRisky(String test) throws MyEx {
        System.out.print("h");
        if ("yes".equals(test)) {
            throw new MyEx();
        }
    }
}
