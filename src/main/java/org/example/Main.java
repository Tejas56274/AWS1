package org.example;

/**
 * Simple demonstration class used by the Maven build.
 * Prints a greeting and iterates a small loop.
 */
public class Main {

    /**
     * Entry point of the application.
     *
     * @param args command‑line arguments (not used)
     */
    public static void main(String[] args) {
        System.out.println("Hello Maven");

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}