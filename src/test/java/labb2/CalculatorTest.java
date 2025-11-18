package labb2;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Набор тестов для проверки работы калькулятора с различными выражениями и переменными.
 */
public class CalculatorTest {

    /**
     * Проверяет вычисление простого выражения без переменных.
     */
    @Test
    public void testSimple() {
        Calculator c = new Calculator(name -> 0.0);
        assertEquals(7, c.evaluate("3+4"));
    }

    /**
     * Проверяет вычисление выражения с использованием скобок.
     */
    @Test
    public void testWithParentheses() {
        Calculator c = new Calculator(name -> 0.0);
        assertEquals(14, c.evaluate("2*(3+4)"));
    }

    /**
     * Проверяет вычисление выражения с использованием переменной.
     */
    @Test
    public void testVariables() {
        Calculator c = new Calculator(name -> {
            if (name.equals("x")) return 5.0;
            return 0.0;
        });
        assertEquals(10, c.evaluate("2*x"));
    }

    /**
     * Проверяет вычисление выражения с несколькими переменными.
     * Ожидается корректная подстановка значений для 'a' и 'b'.
     */
    @Test
    public void testMultipleVariables() {
        Calculator c = new Calculator(name -> {
            switch (name) {
                case "a": return 2.0;
                case "b": return 3.0;
                default: return 0.0;
            }
        });
        assertEquals(11, c.evaluate("a + b*3"));
    }

    /**
     * Проверяет вычисление выражения с отрицательными числами и переменными.
     * Ожидается корректная обработка отрицательных значений.
     */
    @Test
    public void testNegativeNumbersAndVariables() {
        Calculator c = new Calculator(name -> {
            if (name.equals("y")) return -4.0;
            return 0.0;
        });
        assertEquals(-7, c.evaluate("y - 3"));
    }

    /**
     * Проверяет вычисление выражения с делением и переменной.
     * Ожидается корректное выполнение деления.
     */
    @Test
    public void testDivisionWithVariable() {
        Calculator c = new Calculator(name -> {
            if (name.equals("z")) return 8.0;
            return 1.0;
        });
        assertEquals(4, c.evaluate("z / 2"));
    }

    /**
     * Проверяет вычисление выражения с вложенными скобками и переменными.
     * Ожидается корректная обработка порядка операций.
     */
    @Test
    public void testNestedParenthesesWithVariables() {
        Calculator c = new Calculator(name -> {
            if (name.equals("x")) return 2.0;
            if (name.equals("y")) return 3.0;
            return 0.0;
        });
        assertEquals(10, c.evaluate("(x + y) * x"));
    }
}

