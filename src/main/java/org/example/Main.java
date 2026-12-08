package org.example;

/**
 * Entry point for the {@code org.example} package demonstration.
 *
 * The program prints a greeting and then iterates from 1 to 5,
 * outputting each value. Adding Javadoc makes the intent of the code
 * explicit and aids future maintainers.
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello Maven");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}
