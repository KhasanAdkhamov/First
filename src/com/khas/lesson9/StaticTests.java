package com.khas.lesson9;

public class StaticTests extends StaticSuper{
    static int rand;

    static {
        rand = (int) (Math.random() * 6);
        System.out.println("static block" + rand);
    }

    StaticTests() {
        System.out.println("Constructor");
    }

    public static void main(String[] args) {
        System.out.println("main");
        StaticTests staticTests = new StaticTests();
    }
}
