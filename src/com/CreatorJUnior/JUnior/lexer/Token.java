package lexer;

/**
 * Токен лексера
 */
public class Token {
    public EnumToken type; // тип токена
    public String value;   // текст токена
    public int startLine;  // номер строки начала
    public int startChar;  // позиция символа начала
    public int endLine;    // номер строки конца
    public int endChar;    // позиция символа конца
    public Token(EnumToken type, String value, int startLine, int startChar, int endLine, int endChar) {
        this.type = type;
        this.value = value;
        this.startLine = startLine;
        this.startChar = startChar;
        this.endLine = endLine;
        this.endChar = endChar;
    }
    @Override
    public String toString() {return type + " [" + startLine + ":" + startChar + " - " + endLine + ":" + endChar + "] " + value;}
}
