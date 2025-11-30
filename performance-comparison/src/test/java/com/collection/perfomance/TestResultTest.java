package com.collection.performance;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit тесты для класса TestResult.
 */
class TestResultTest {

    @Test
    void testConstructorAndGetters() {
        String listType = "ArrayList";
        String operationName = "add";
        int operationCount = 1000;
        long durationNanos = 1_000_000; // 1 ms

        TestResult result = new TestResult(listType, operationName, operationCount, durationNanos);

        assertEquals(listType, result.getListType());
        assertEquals(operationName, result.getOperationName());
        assertEquals(operationCount, result.getOperationCount());
        assertEquals(durationNanos, result.getDurationNanos());
    }

    @Test
    void testGetDurationMs() {
        long durationNanos = 1_500_000; // 1.5 ms
        TestResult result = new TestResult("LinkedList", "get", 1000, durationNanos);

        assertEquals(1.5, result.getDurationMs(), 0.001);
    }

    @Test
    void testToString() {
        TestResult result = new TestResult("ArrayList", "delete", 500, 2_000_000);
        String stringRepresentation = result.toString();

        assertTrue(stringRepresentation.contains("ArrayList"));
        assertTrue(stringRepresentation.contains("delete"));
        assertTrue(stringRepresentation.contains("500"));
    }
}