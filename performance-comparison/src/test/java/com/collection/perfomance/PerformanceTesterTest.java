package com.collection.performance;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

/**
 * Unit тесты для класса PerformanceTester.
 */
class PerformanceTesterTest {

    private PerformanceTester tester;
    private static final int TEST_OPERATION_COUNT = 100;

    @BeforeEach
    void setUp() {
        tester = new PerformanceTester(TEST_OPERATION_COUNT);
    }

    @Test
    void testConstructorWithValidCount() {
        assertDoesNotThrow(() -> new PerformanceTester(1000));
    }

    @Test
    void testConstructorWithInvalidCount() {
        assertThrows(IllegalArgumentException.class, () -> new PerformanceTester(0));
        assertThrows(IllegalArgumentException.class, () -> new PerformanceTester(-100));
    }

    @Test
    void testRunAllTestsCompletesWithoutException() {
        assertDoesNotThrow(() -> tester.runAllTests());
    }

    @Test
    void testResultsAreCollected() {
        tester.runAllTests();
        List<TestResult> results = tester.getResults();

        assertNotNull(results);
        assertFalse(results.isEmpty());

        // Должны быть результаты для обеих реализаций List и всех операций
        assertTrue(results.size() >= 10); // 2 списка × 5 операций = 10 результатов
    }

    @Test
    void testResultProperties() {
        tester.runAllTests();
        List<TestResult> results = tester.getResults();

        TestResult firstResult = results.get(0);

        assertNotNull(firstResult.getListType());
        assertNotNull(firstResult.getOperationName());
        assertEquals(TEST_OPERATION_COUNT, firstResult.getOperationCount());
        assertTrue(firstResult.getDurationNanos() >= 0);
        assertTrue(firstResult.getDurationMs() >= 0);
    }
}