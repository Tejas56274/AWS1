package org.example;

/**
 * Example main class demonstrating a simple loop.
 */
public class Main {

    /**
     * Prints a greeting and iterates from 1 to 5, printing each value.
     * @param args command line arguments (unused)
     */
    public static void main(String[] args) {
        System.out.println("Hello Maven");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}