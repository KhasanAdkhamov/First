package com.khas.lesson5;

public class MyDodList {
    private Dog[] dogs = new Dog[5];
    private int nextIndex = 0;

    public void add(Dog d) {
        if (nextIndex > dogs.length) {
            dogs[nextIndex] = d;
            System.out.println("dogs added " + nextIndex);
            nextIndex++;
        }
    }

}
