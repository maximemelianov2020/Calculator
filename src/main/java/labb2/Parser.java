package labb2;

/**
 * Класс Parser реализует парсер и вычислитель арифметических выражений с поддержкой переменных и базовых функций.
 */
public class Parser {
    private final Tokenizer tz;
    private final VariableProvider variables;

    /**
     * Создаёт новый парсер для заданного токенизатора и провайдера переменных.
     *
     * @param tz токенизатор, разбивающий выражение на токены
     * @param vp провайдер переменных для получения их значений
     */
    public Parser(Tokenizer tz, VariableProvider vp) {
        this.tz = tz;
        this.variables = vp;
    }

    /**
     * Разбирает и вычисляет выражение, поддерживая операции сложения и вычитания.
     *
     * @return результат вычисления выражения
     */
    public double parseExpression() {
        double v = parseTerm();
        while (tz.current().type() == TokenType.PLUS || tz.current().type() == TokenType.MINUS) {
            Token op = tz.current();
            tz.next();
            double rhs = parseTerm();
            switch (op.type()) {
                case PLUS: v += rhs; break;
                case MINUS: v -= rhs; break;
                default: throw new IllegalStateException("Неподдерживаемый оператор: " + op.type());
            }
        }
        return v;
    }

    /**
     * Разбирает и вычисляет терм, поддерживая умножение и деление.
     *
     * @return результат вычисления терма
     */
    private double parseTerm() {
        double v = parseFactor();
        while (tz.current().type() == TokenType.MUL || tz.current().type() == TokenType.DIV) {
            Token op = tz.current();
            tz.next();
            double rhs = parseFactor();
            switch (op.type()) {
                case MUL: v *= rhs; break;
                case DIV: v /= rhs; break;
                default: throw new IllegalStateException("Неподдерживаемый оператор: " + op.type());
            }
        }
        return v;
    }

    /**
     * Разбирает и вычисляет фактор: число, переменную, функцию, выражение в скобках или унарный минус.
     *
     * @return результат вычисления фактора
     */
    private double parseFactor() {
        Token t = tz.current();

        // унарный минус
        if (t.type() == TokenType.MINUS) {
            tz.next();
            return -parseFactor();
        }

        if (t.type() == TokenType.NUMBER) {
            tz.next();
            return Double.parseDouble(t.text());
        }

        if (t.type() == TokenType.IDENT) {
            String name = t.text();
            tz.next();

            // функция: f(x)
            if (tz.current().type() == TokenType.LPAREN) {
                tz.next();
                double arg = parseExpression();

                if (tz.current().type() != TokenType.RPAREN)
                    throw new RuntimeException("Ожидалась закрывающая скобка");
                tz.next();

                return evalFunction(name, arg);
            }

            // переменная
            return variables.get(name);
        }

        if (t.type() == TokenType.LPAREN) {
            tz.next();
            double v = parseExpression();
            if (tz.current().type() != TokenType.RPAREN)
                throw new RuntimeException("Ожидалась закрывающая скобка");
            tz.next();
            return v;
        }

        throw new RuntimeException("Неожиданный токен: " + t.text());
    }

    /**
     * Вызывает математическую функцию по имени.
     *
     * @param name имя функции
     * @param x аргумент функции
     * @return результат вычисления функции
     */
    private double evalFunction(String name, double x) {
        switch (name) {
            case "sin": return Math.sin(x);
            case "cos": return Math.cos(x);
            case "tan": return Math.tan(x);
            case "sqrt": return Math.sqrt(x);
            case "log": return Math.log(x);
            case "abs": return Math.abs(x);
            case "exp": return Math.exp(x);
            default: throw new RuntimeException("Неизвестная функция: " + name);
        }
    }
}

