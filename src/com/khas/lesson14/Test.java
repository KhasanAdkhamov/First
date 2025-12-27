package com.khas.lesson14;

public class Test {
    public static void main(String[] args) {
        test(args);
    }

    public static void test(String... args) {
        for (String arf: args) {
            System.out.println(arf);
        }
    }
}
