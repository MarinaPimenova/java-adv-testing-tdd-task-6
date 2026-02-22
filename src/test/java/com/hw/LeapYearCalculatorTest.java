package com.hw;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class LeapYearCalculatorTest {

    @Test
    void shouldReturnTrueForYearDivisibleBy400() {
        assertThat(LeapYearCalculator.isLeapYear(2000)).isTrue();
    }

    @Test
    void shouldReturnFalseForYearDivisibleBy100ButNot400() {
        assertThat(LeapYearCalculator.isLeapYear(1900)).isFalse();
    }

    @Test
    void shouldReturnTrueForYearDivisibleBy4ButNot100() {
        assertThat(LeapYearCalculator.isLeapYear(2024)).isTrue();
    }

    @Test
    void shouldReturnFalseForYearNotDivisibleBy4() {
        assertThat(LeapYearCalculator.isLeapYear(2023)).isFalse();
    }
}


