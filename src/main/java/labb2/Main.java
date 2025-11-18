package labb2;

import java.util.Scanner;

/**
 * Главный класс программы. Запрашивает у пользователя выражение, вычисляет его и выводит результат.
 */
public class Main {
    /**
     * Точка входа в программу.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите выражение:");
        String expr = sc.nextLine();

        try {
            Calculator calc = new Calculator(new ConsoleVariableProvider(sc));
            double result = calc.evaluate(expr);
            System.out.println("Результат: " + result);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}

