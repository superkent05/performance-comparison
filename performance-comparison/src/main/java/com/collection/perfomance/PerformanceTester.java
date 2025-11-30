package com.collection.performance;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Класс для тестирования производительности ArrayList и LinkedList.
 * Сравнивает основные операции: добавление, удаление и получение элементов.
 */
public class PerformanceTester {

    private final int operationCount;
    private final List<TestResult> results;

    /**
     * Конструктор с указанием количества операций для тестирования.
     *
     * @param operationCount количество операций для выполнения в каждом тесте
     */
    public PerformanceTester(int operationCount) {
        if (operationCount <= 0) {
            throw new IllegalArgumentException("Operation count must be positive");
        }
        this.operationCount = operationCount;
        this.results = new ArrayList<>();
    }

    /**
     * Запускает все тесты производительности для ArrayList и LinkedList.
     */
    public void runAllTests() {
        System.out.println("Starting performance tests with " + operationCount + " operations...");

        // Тестирование ArrayList
        testListPerformance("ArrayList", new ArrayList<>());

        // Тестирование LinkedList
        testListPerformance("LinkedList", new LinkedList<>());

        printResults();
    }

    /**
     * Тестирует производительность конкретной реализации List.
     *
     * @param listName название тестируемого списка (для отображения в результатах)
     * @param list тестируемый список
     */
    private void testListPerformance(String listName, List<Integer> list) {
        System.out.println("\nTesting " + listName + "...");

        // Тест добавления в конец
        measureOperation(listName, "add (end)", list,
                lst -> performAddOperations(lst));

        // Тест добавления в начало
        measureOperation(listName, "add (start)", list,
                lst -> performAddToStartOperations(lst));

        // Тест получения элементов
        measureOperation(listName, "get", list,
                lst -> performGetOperations(lst));

        // Тест удаления из конца
        measureOperation(listName, "delete (end)", list,
                lst -> performRemoveFromEndOperations(lst));

        // Тест удаления из начала
        measureOperation(listName, "delete (start)", list,
                lst -> performRemoveFromStartOperations(lst));
    }

    /**
     * Измеряет время выполнения операции и сохраняет результат.
     *
     * @param listName название списка
     * @param operationName название операции
     * @param list список для тестирования
     * @param operation тестируемая операция
     */
    private void measureOperation(String listName, String operationName,
                                  List<Integer> list, Consumer<List<Integer>> operation) {
        // Подготовка списка для теста
        prepareListForTest(list);

        long startTime = System.nanoTime();
        operation.accept(list);
        long endTime = System.nanoTime();

        long duration = endTime - startTime;
        results.add(new TestResult(listName, operationName, operationCount, duration));
    }

    /**
     * Подготавливает список для тестирования, заполняя его данными.
     *
     * @param list список для подготовки
     */
    private void prepareListForTest(List<Integer> list) {
        list.clear();
        for (int i = 0; i < operationCount; i++) {
            list.add(i);
        }
    }

    /**
     * Выполняет операции добавления в конец списка.
     *
     * @param list список для тестирования
     */
    private void performAddOperations(List<Integer> list) {
        list.clear();
        for (int i = 0; i < operationCount; i++) {
            list.add(i);
        }
    }

    /**
     * Выполняет операции добавления в начало списка.
     *
     * @param list список для тестирования
     */
    private void performAddToStartOperations(List<Integer> list) {
        list.clear();
        for (int i = 0; i < operationCount; i++) {
            list.add(0, i);
        }
    }

    /**
     * Выполняет операции получения элементов из списка.
     *
     * @param list список для тестирования
     */
    private void performGetOperations(List<Integer> list) {
        for (int i = 0; i < operationCount; i++) {
            list.get(i % list.size());
        }
    }

    /**
     * Выполняет операции удаления из конца списка.
     *
     * @param list список для тестирования
     */
    private void performRemoveFromEndOperations(List<Integer> list) {
        while (!list.isEmpty()) {
            list.remove(list.size() - 1);
        }
    }

    /**
     * Выполняет операции удаления из начала списка.
     *
     * @param list список для тестирования
     */
    private void performRemoveFromStartOperations(List<Integer> list) {
        while (!list.isEmpty()) {
            list.remove(0);
        }
    }

    /**
     * Выводит результаты тестирования в виде таблицы.
     */
    public void printResults() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("PERFORMANCE TEST RESULTS");
        System.out.println("=".repeat(80));
        System.out.printf("%-12s %-15s %-12s %-15s%n",
                "List Type", "Operation", "Count", "Time (ms)");
        System.out.println("-".repeat(80));

        for (TestResult result : results) {
            System.out.printf("%-12s %-15s %-12d %-15.3f%n",
                    result.getListType(),
                    result.getOperationName(),
                    result.getOperationCount(),
                    result.getDurationMs());
        }
        System.out.println("=".repeat(80));
    }

    /**
     * Возвращает список результатов тестирования.
     *
     * @return список результатов
     */
    public List<TestResult> getResults() {
        return new ArrayList<>(results);
    }
}