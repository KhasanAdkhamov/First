package com.khas.lesson4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class GameHelper {
    private static final String alphabet = "abcdefg";
    private int gridLength = 7;
    private int gridSize = 49;
    private int[] grid = new int[gridSize];
    private int comCount = 0;

    public String getUserPrint(String promt) {
        String inputLine = null;
        System.out.print(promt + " ");
        try {
            BufferedReader is = new BufferedReader(new InputStreamReader(System.in));
             inputLine = is.readLine();
            if (inputLine.length() == 0) return null;
        } catch (IOException e) {
            System.out.println(e);
        }
        return inputLine.toLowerCase();
    }

    public ArrayList<String> placeDotCom(int comSize) {
        ArrayList<String> alphaCells = new ArrayList<>();
        String [] alphacoords = new String[comSize];  //хранит координаты типа f6
        String temp = null;                           //временная строка для конкатенации
        int [] coords = new int[comSize];             //координаты текущего сайта
        int attempt = 0;                              //счетчик текущих попыток
        boolean succes = false;                       //нашли подходящее местоположение?
        int location = 0;                             //текущее начальное местоположение

        comCount++;                                   //энный сайт для размещения
        int incr = 1;                                 //устанавливаем горизонтальный инкремент
        if ((comCount % 2) == 1) {                    //если нечетный (размещаем вертикально)
            incr = gridLength;                        //Устанавливаем вертикальный инкремент
        }

        while (!succes && attempt++ < 200) {               //главный поисковый цикл
            location = (int) Math.random() * gridSize;     //получаем случайную стартовую точку
            //System.out.println("пробуем" + location);
            int x = 0;                                     //энная позиция в сайте, которую нужно разместить
            succes = true;                                 //предполагаем успешный исход
            while (succes && x < comSize) {                //ищем соседнюю неиспользованную ячейку
                if (grid[location] == 0) {                 //если еще не используется
                    coords[x++] = location;                //сохраняем местоположение
                    location += incr;                      //пробуем следующую соседнюю ячейку
                    if (location >= gridSize) {            //вышли за рамки вниз
                        succes = false;                    //неудача
                    }
                    if (x > 0 && (location % gridSize == 0)) {   //вышли за рамки правый край
                        succes = false;                          //неудача
                    }
                } else {                                        //нашли уже использующееся местоположение
                    //System.out.println("используется" + location);
                    succes = false;
                }
            }
        }                                                  //конец while
        int x = 0;                                         //переводим местоположение в символ.координаты
        int row = 0;
        int column = 0;
        //System.out.println("\n");
        while (x < comSize) {
            grid[coords[x]] = 1;                              //помечаем ячейки на главной сетке как использованные
            row = (int) (coords[x] / gridLength);             //получаем значение строки
            column = coords[x] % gridLength;                  //получаем числовое значение столбца
            temp = String.valueOf(alphabet.charAt(column));   //преобразуем его в строковый символ

            alphaCells.add(temp.concat(Integer.toString(row)));
            x++;
            //System.out.print(" coord " +x+ " = " + alphaCells.get(x-1));
        }
        //System.out.println("\n");
        return alphaCells;
    }
}
