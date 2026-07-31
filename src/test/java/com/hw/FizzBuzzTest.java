package com.hw;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class FizzBuzzTest {

    // Run tests → FAIL (FizzBuzz class does not exist yet)
    @Test
    void shouldReturnFizzWhenNumberDivisibleByThree() {
        assertThat(FizzBuzz.fizzBuzz(3)).isEqualTo("Fizz");
    }

    // STEP 3 – Add Next Test
    @Test
    void shouldReturnBuzzWhenNumberDivisibleByFive() {
        assertThat(FizzBuzz.fizzBuzz(5)).isEqualTo("Buzz");
    }

    @Test
    void shouldReturnFizzBuzzWhenNumberDivisibleByThreeAndFive() {
        assertThat(FizzBuzz.fizzBuzz(15)).isEqualTo("FizzBuzz");
    }

    // STEP 6 – Add Test for Normal Number
    @Test
    void shouldReturnNumberWhenNotDivisibleByThreeOrFive() {
        assertThat(FizzBuzz.fizzBuzz(7)).isEqualTo("7");
    }
}
