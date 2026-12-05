package com.hcl.assignment4;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GradeAnalyzerTest {
    private final GradeAnalyzer analyzer = new GradeAnalyzer();

    @Test
    void marksAbovePassMarkShouldPass() {
        assertTrue(analyzer.isPass(75));
    }

    @Test
    void marksEqualToPassMarkShouldPass() {
        assertTrue(analyzer.isPass(50));
    }

    @Test
    void marksBelowPassMarkShouldFail() {
        assertFalse(analyzer.isPass(49));
    }

    @Test
    void normalizeNameShouldRemoveExtraSpaces() {
        assertEquals("Anu", analyzer.normalizeName("  Anu  "));
    }

    @Test
    void blankNameShouldReturnNullAfterNormalization() {
        assertNull(analyzer.normalizeName("   "));
    }

    @Test
    void resultShouldContainStudentNameAndStatus() {
        assertEquals("Ravi: Pass", analyzer.getResult(" Ravi ", 50));
    }

    @Test
    void invalidMarksShouldThrowException() {
        assertThrows(IllegalArgumentException.class,
                () -> analyzer.getResult("Anu", 101));
    }

    @Test
    void blankStudentNameShouldThrowExceptionWhenGettingResult() {
        assertThrows(IllegalArgumentException.class,
                () -> analyzer.getResult("   ", 70));
    }
}
