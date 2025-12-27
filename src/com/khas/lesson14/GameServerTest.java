package com.khas.lesson14;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class GameServerTest {
    public static void main(String[] args) {
        GameCharacter one = new GameCharacter(50, "Warrior", new String[]{"knife", "field"});
        GameCharacter two = new GameCharacter(20, "Mag", new String[]{"Wizard", "magic"});

        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream("Game.ser"));
            objectOutputStream.writeObject(one);
            objectOutputStream.writeObject(two);
            objectOutputStream.close();
        } catch (Exception e) {

        }
        System.out.println(one.getName());

        try {
            ObjectInputStream ob = new ObjectInputStream(new FileInputStream("Game.ser"));
            GameCharacter one1 = (GameCharacter)ob.readObject();
            GameCharacter two1 = (GameCharacter) ob.readObject();
            ob.close();
            System.out.println(two1.getName());
            System.out.println(one.getName());
        } catch (Exception e) {

        }

    }
}
