package com.hcl.assignment8.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {
    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest(name = "marks {0} should produce grade {1}")
    @CsvSource({
            "0, F",
            "49, F",
            "50, C",
            "74, C",
            "75, B",
            "100, A"
    })
    void calculatesGradesAtBoundaryMarks(int marks, String expectedGrade) {
        assertEquals(expectedGrade, calculator.calculateGrade(marks));
    }

    @Test
    void rejectsMarksBelowZero() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGrade(-1));
    }

    @Test
    void rejectsMarksAboveOneHundred() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateGrade(101));
    }
}
