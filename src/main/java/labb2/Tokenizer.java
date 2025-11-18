package labb2;

/**
 * Tokenizer выполняет лексический анализ строки, разбивая её на токены.
 * Поддерживает числа, идентификаторы и базовые арифметические операторы.
 */
public class Tokenizer {
    /** Входная строка без пробелов. */
    private final String text;
    /** Текущая позиция в строке. */
    private int pos = 0;
    /** Текущий токен. */
    private Token current;

    /**
     * Создаёт новый объект Tokenizer для заданной строки.
     * @param text строка для лексического анализа
     */
    public Tokenizer(String text) {
        this.text = text.replaceAll("\s+", "");
        next();
    }

    /**
     * Возвращает текущий токен.
     * @return текущий токен
     */
    public Token current() {
        return current;
    }

    /**
     * Считывает следующий токен из входной строки.
     * Если достигнут конец строки, устанавливает токен EOF.
     * @throws RuntimeException если встречен недопустимый символ
     */
    public void next() {
        if (pos >= text.length()) {
            current = new Token(TokenType.EOF, "");
            return;
        }

        char c = text.charAt(pos);

        if (isNumberStart(c)) {
            current = new Token(TokenType.NUMBER, parseNumber());
            return;
        }

        if (Character.isLetter(c)) {
            current = new Token(TokenType.IDENT, parseIdent());
            return;
        }

        pos++;
        switch (c) {
            case '+': current = new Token(TokenType.PLUS, "+"); return;
            case '-': current = new Token(TokenType.MINUS, "-"); return;
            case '*': current = new Token(TokenType.MUL, "*"); return;
            case '/': current = new Token(TokenType.DIV, "/"); return;
            case '(': current = new Token(TokenType.LPAREN, "("); return;
            case ')': current = new Token(TokenType.RPAREN, ")"); return;
            default:
                throw new RuntimeException("Недопустимый символ: " + c);
        }
    }

    /**
     * Проверяет, может ли символ быть началом числа (цифра или точка).
     * @param c символ для проверки
     * @return true если символ - цифра или точка
     */
    private boolean isNumberStart(char c) {
        return Character.isDigit(c) || c == '.';
    }

    /**
     * Считывает число из текущей позиции.
     * @return строковое представление числа
     */
    private String parseNumber() {
        StringBuilder sb = new StringBuilder();
        boolean dotSeen = false;
        while (pos < text.length()) {
            char ch = text.charAt(pos);
            if (Character.isDigit(ch)) {
                sb.append(ch);
                pos++;
            } else if (ch == '.' && !dotSeen) {
                sb.append(ch);
                dotSeen = true;
                pos++;
            } else {
                break;
            }
        }
        return sb.toString();
    }

    /**
     * Считывает идентификатор из текущей позиции.
     * @return строковое представление идентификатора
     */
    private String parseIdent() {
        StringBuilder sb = new StringBuilder();
        while (pos < text.length() && Character.isLetterOrDigit(text.charAt(pos))) {
            sb.append(text.charAt(pos));
            pos++;
        }
        return sb.toString();
    }
}
