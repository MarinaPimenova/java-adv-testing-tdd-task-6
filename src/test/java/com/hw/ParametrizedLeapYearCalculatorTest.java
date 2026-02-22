package com.hw;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;

class ParametrizedLeapYearCalculatorTest {

    @ParameterizedTest(name = "Year {0} -> leap: {1}")
    @CsvSource({
            "2000, true",
            "1900, false",
            "2024, true",
            "2023, false",
            "1600, true",
            "1700, false"
    })
    void shouldCorrectlyDetermineLeapYear(int year, boolean expected) {
        assertThat(LeapYearCalculator.isLeapYear(year))
                .isEqualTo(expected);
    }
}

