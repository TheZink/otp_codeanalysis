package org.example.week4_lect_demo;

import java.util.logging.Logger;

public class CodeAnalysis {
    public static void main(String[] args) {
        Logger log = Logger.getLogger(CodeAnalysis.class.getName());
        log.info("The 'addValuse' result is: " + addValues(3, 2));
        log.info("The 'multiplyValues' result is: " + addValues(3, 2));
        log.info("The 'divideValues' result is: " + addValues(6, 2));
        log.info("The 'subtractValues' result is: " + addValues(3, 2));
    }

    public static int addValues(int a, int b) {
        return a + b;
    }

   public static double multiplyValues(int a, int b){
        return a * b;
   }

    public static double divideValues(int a, int b){
        return a / b;
    }

    public static double subtractValues(int a, int b){
        return a - b;
    }
}
