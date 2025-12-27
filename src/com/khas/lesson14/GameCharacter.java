package com.khas.lesson14;

import java.io.Serializable;

public class GameCharacter implements Serializable {
    private int power;
    private String name;
    private String[] weapons;

    /**
     *
     * @param p инициализация обЪекта power
     * @param n инициализация переменной name
     * @param w
     */
    public GameCharacter(int p, String n, String[] w) {
        this.power = p;
        this.name = n;
        this.weapons = w;
    }

    /**
     *
     * @return
     */
    public int getPower() {
        return power;
    }

    public String getName() {
        return name;
    }

    public String[] getWeapons() {
        return weapons;
    }
}
