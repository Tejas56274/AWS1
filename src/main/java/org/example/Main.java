package org.example;

/**
 * Entry point for the example application.
 * Prints a greeting and iterates from 1 to 5.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello Maven");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}
