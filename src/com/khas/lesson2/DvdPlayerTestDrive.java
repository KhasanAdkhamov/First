package com.khas.lesson2;

public class DvdPlayerTestDrive {
    public static void main(String[] args) {
        DvdPlayer d = new DvdPlayer();
        d.playDvd();
        d.canRecord = true;

        if (d.canRecord == true) {
            d.recordDvd();
        }
    }
}
