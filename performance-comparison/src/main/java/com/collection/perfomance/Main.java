package com.collection.performance;

/**
 * Главный класс приложения для запуска тестов производительности.
 */
public class Main {

    /**
     * Точка входа в приложение.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try {
            int operationCount = 10000; // Можно изменить на нужное количество

            PerformanceTester tester = new PerformanceTester(operationCount);
            tester.runAllTests();

        } catch (Exception e) {
            System.err.println("Error during performance testing: " + e.getMessage());
            e.printStackTrace();
        }
    }
}