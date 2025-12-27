package com.khas.testFile;

import java.io.File;

public class PrintFiles {
    public static void main(String[] args) {
        File file = new File("RandomDirectory");

        //traversFile(file, 0);

    }

    public static void traversFile(File file, int level) {
        System.out.println(" ".repeat(level) + file.getName());
        if (file.isFile()) {
            return;
        }

    }
}

