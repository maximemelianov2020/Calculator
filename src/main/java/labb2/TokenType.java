package labb2;

/**
 * Перечисление TokenType определяет типы токенов, используемых в лексическом анализаторе.
 */
public enum TokenType {
    NUMBER,
    IDENT,
    PLUS, MINUS,
    MUL, DIV,
    LPAREN, RPAREN,
    EOF
}