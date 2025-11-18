package labb2;

/**
 * Калькулятор для вычисления выражений с поддержкой переменных.
 */
public class Calculator {
    /** Провайдер переменных для подстановки значений в выражение. */
    private final VariableProvider variableProvider;

    /**
     * Создаёт калькулятор с заданным провайдером переменных.
     *
     * @param provider объект, предоставляющий значения переменных
     */
    public Calculator(VariableProvider provider) {
        this.variableProvider = provider;
    }

    /**
     * Вычисляет значение арифметического выражения.
     *
     * @param expr строка с выражением для вычисления
     * @return результат вычисления выражения
     */
    public double evaluate(String expr) {
        Tokenizer tokenizer = new Tokenizer(expr);
        Parser parser = new Parser(tokenizer, variableProvider);
        return parser.parseExpression();
    }
}