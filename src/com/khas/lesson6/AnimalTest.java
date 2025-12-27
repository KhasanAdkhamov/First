package com.khas.lesson6;

import com.khas.lesson5.Cat;
import com.khas.lesson5.Dog;

public class AnimalTest {
    public static void main(String[] args) {
        Dog d = new Dog();
        Cat c = new Cat();
        MyAnimalList list = new MyAnimalList();
        list.add(c);
        list.add(d);
    }
}
