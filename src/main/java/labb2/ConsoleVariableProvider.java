package labb2;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Реализация {@link VariableProvider}, которая запрашивает значения переменных у пользователя через консоль.
 * Кэширует введённые значения для повторного использования.
 */
public class ConsoleVariableProvider implements VariableProvider {
    /** Кэш для уже введённых пользователем значений переменных. */
    private final Map<String, Double> cache = new HashMap<>();
    /** Сканер для чтения ввода пользователя. */
    private final Scanner scanner;

    /**
     * Создаёт новый экземпляр ConsoleVariableProvider.
     *
     * @param sc Сканер для чтения ввода пользователя.
     */
    public ConsoleVariableProvider(Scanner sc) {
        this.scanner = sc;
    }

    /**
     * Получает значение переменной по имени. Если значение уже введено ранее, возвращает его из кэша.
     * Иначе запрашивает у пользователя и сохраняет в кэш.
     *
     * @param varName имя переменной
     * @return значение переменной, введённое пользователем
     */
    @Override
    public double get(String varName) {
        if (cache.containsKey(varName)) {
            return cache.get(varName);
        }
        System.out.print("Введите значение переменной " + varName + ": ");
        double v = scanner.nextDouble();
        cache.put(varName, v);
        return v;
    }
}
