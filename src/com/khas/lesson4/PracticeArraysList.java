package com.khas.lesson4;

import java.util.ArrayList;

public class PracticeArraysList {
    public static void main(String[] args) {
        ArrayList<String> a = new ArrayList<>();
        a.add(0, "ноль");
        a.add(1, "один");
        a.add(2, "два");
        a.add(3, "три");
        System.out.println(a);
        if (a.contains("три")) {
            a.add("четыре");
        }
        a.remove(2);
        System.out.println(a);
        if (a.indexOf("четыре") != 4) {
            a.add(4, "4.2");
        }
        System.out.println(a);
        if (a.contains("два")) {
            a.add("2.2");
        }
        System.out.println(a);

        for (String element: a) {
            System.out.println(element);
        }
        System.out.println(" ");
    }
}
