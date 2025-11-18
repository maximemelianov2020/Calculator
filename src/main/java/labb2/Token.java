package labb2;

/**
 * Класс Token представляет токен с типом и текстовым значением.
 */
public class Token {
    private final TokenType type;
    private final String text;

    /**
     * Создаёт токен с указанным типом и текстом.
     *
     * @param type тип токена
     * @param text текстовое значение токена
     */
    public Token(TokenType type, String text) {
        this.type = type;
        this.text = text;
    }

    /**
     * Возвращает тип токена.
     *
     * @return тип токена
     */
    public TokenType type() { return type; }

    /**
     * Возвращает текстовое значение токена.
     *
     * @return текст токена
     */
    public String text() { return text; }
}
