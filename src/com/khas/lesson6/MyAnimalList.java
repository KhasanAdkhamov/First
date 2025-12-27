package com.khas.lesson6;

public class MyAnimalList {
    Animal[] animals = new Animal[5];
    int index = 0;

    public void add(Animal a) {
        if (index < animals.length) {
            animals[index] = a;
            System.out.println("Animals added " + index);
            index++;
        }
    }
}
