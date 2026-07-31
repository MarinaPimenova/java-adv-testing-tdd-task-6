package com.hw;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class ParametrizedFizzBuzzTest {

    @ParameterizedTest(name = "fizzBuzz({0}) should return \"{1}\"")
    @CsvSource({
            "3, Fizz",
            "5, Buzz",
            "15, FizzBuzz",
            "7, 7",
            "1, 1",
            "9, Fizz",
            "10, Buzz",
            "30, FizzBuzz"
    })
    void shouldReturnExpectedFizzBuzzValue(int input, String expected) {
        assertThat(FizzBuzz.fizzBuzz(input))
                .isEqualTo(expected);
    }
}

