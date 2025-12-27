package com.khas.lesson9;

public class StaticSuper {
    static {
        System.out.println("родительский статический блок");
    }

    StaticSuper() {
        System.out.println("родительский конструктор");
    }
}
