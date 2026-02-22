package com.hw;

// create FizzBuzz class
// STEP 2 – Minimal Implementation (Make it Pass)
public class FizzBuzz {

    public static String fizzBuzz(int number) {
        boolean divisibleBy3 = number % 3 == 0;
        boolean divisibleBy5 = number % 5 == 0;

        if (divisibleBy3 && divisibleBy5) {
            return "FizzBuzz";
        }
        if (divisibleBy3) {
            return "Fizz";
        }
        if (divisibleBy5) {
            return "Buzz";
        }
        return String.valueOf(number);
    }
}
