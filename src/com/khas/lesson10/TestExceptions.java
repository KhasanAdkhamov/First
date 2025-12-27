package com.khas.lesson10;

public class TestExceptions {
    public static void main(String[] args) {
        String s = "yes";
        try {
            System.out.println("start block try");
            doRisky(s);
            System.out.println("end block try");
        } catch (ScaryException exception) {
            System.out.println("terribly exception");
        } finally {
            System.out.println("finnaly");
        }
        System.out.println("end main");
    }

    public static void doRisky(String s) throws ScaryException{
        System.out.println("начало опасного метода");
        if ("yes".equals(s)) {
            throw new ScaryException();
        }
        System.out.println("конец опасного метода");
        return;
    }
}
