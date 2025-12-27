package com.khas.lesson4;

import java.util.ArrayList;

public class DotCom {
    private ArrayList<String> locationCells;
    private String name;

    public void setLocationCells(ArrayList<String> loc) {
        locationCells = loc;
    }

    public void setName(String n) {
        name = n;
    }

    public String checkYourself(String userPrint) {
        String result = "мимо";
        int index = locationCells.indexOf(userPrint);
        if (index >= 0) {
            locationCells.remove(index);

            if (locationCells.isEmpty()) {
                result = "потопил";
                System.out.println("Вы потопили " + name);
            } else {
                result = "попал";
            }
        }
        return result;
    }
}
