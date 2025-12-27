package com.khas.lesson4;

import java.util.ArrayList;

public class DotComBust {
    private GameHelper helper = new GameHelper();
    private ArrayList<DotCom> dotComList = new ArrayList<>();
    private int numOfGuess = 0;

    public void setGame() {
        DotCom one = new DotCom();
        DotCom two = new DotCom();
        DotCom three = new DotCom();
        one.setName("Pets.com");
        two.setName("eToys.com");
        three.setName("Go2.com");
        dotComList.add(one);
        dotComList.add(two);
        dotComList.add(three);

        System.out.println("ваша цель потопить все три сайта");
        System.out.println("Pets.com, eToys.com, Go2.com");
        System.out.println("попытайтесь их за минимальное количество ходов");

        for (DotCom dotComtoSet: dotComList) {
            ArrayList<String> newLocation = helper.placeDotCom(3);
            dotComtoSet.setLocationCells(newLocation);
        }
    }

    public void startGame() {
        while (!dotComList.isEmpty()) {
            String userGuess = helper.getUserPrint("сделай ход");
            checkUsersGuess(userGuess);
        }
    }

    public void checkUsersGuess(String userPrint) {
        numOfGuess++;
        String result = "мимо";

        for (DotCom dotComtest: dotComList) {
            result = dotComtest.checkYourself(userPrint);
            if (result.equals("попал")) {
                break;
            }
            if (result.equals("потопил")) {
                dotComList.remove(dotComtest);
                break;
            }
        }
        System.out.println(result);
    }
}
