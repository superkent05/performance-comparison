package com.collection.performance;

/**
 * Класс для хранения результатов тестирования производительности.
 * Содержит информацию о типе списка, операции, количестве операций и времени выполнения.
 */
public class TestResult {
    private final String listType;
    private final String operationName;
    private final int operationCount;
    private final long durationNanos;

    /**
     * Конструктор для создания результата теста.
     *
     * @param listType тип списка (ArrayList или LinkedList)
     * @param operationName название операции
     * @param operationCount количество выполненных операций
     * @param durationNanos время выполнения в наносекундах
     */
    public TestResult(String listType, String operationName, int operationCount, long durationNanos) {
        this.listType = listType;
        this.operationName = operationName;
        this.operationCount = operationCount;
        this.durationNanos = durationNanos;
    }

    // Геттеры
    public String getListType() { return listType; }
    public String getOperationName() { return operationName; }
    public int getOperationCount() { return operationCount; }
    public long getDurationNanos() { return durationNanos; }

    /**
     * Возвращает время выполнения в миллисекундах.
     *
     * @return время выполнения в миллисекундах
     */
    public double getDurationMs() {
        return durationNanos / 1_000_000.0;
    }

    @Override
    public String toString() {
        return String.format("%s - %s: %d operations in %.3f ms",
                listType, operationName, operationCount, getDurationMs());
    }
}