package com.khas.lesson9;

import java.util.Date;

public class Format {
    public static void main(String[] args) {
        String name = "John";
        int age = 22;
        String result = String.format("name: %s, age: %d", name, age);
        System.out.println(result);

        int sum = 1000000000;
        float sum2 = 213121;
        System.out.println(String.format("%,d, %,.5f", sum, sum2));
        Date today = new Date();
        System.out.println(String.format("%tc", today));
        System.out.println(String.format("%tA, %tr, %tB, %td", today, today, today, today));
        System.out.println(String.format("%tB, %<tA, %<td", today));
    }
}
