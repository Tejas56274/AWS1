package org.example;

/**
 * Example main class that prints a greeting and numbers from 1 to 5.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello Maven");
        printNumbers(5);
    }

    /**
     * Prints numbers from 1 up to the specified limit.
     *
     * @param limit the maximum number to print (inclusive)
     */
    private static void printNumbers(int limit) {
        for (int i = 1; i <= limit; i++) {
            System.out.println("i = " + i);
        }
    }
}