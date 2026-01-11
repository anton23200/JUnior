/**
 * @author: CreatorJUnior
 * @version: 1.0.0
 * @uuid: 1010abs239
 * @time: 10.01.2026 15:57
 */

package lexer;

import org.jetbrains.annotations.NotNull;

public class LexerImplementation{
    public char currentChar;
    public short linePos = 0;
    public short charPos = 0;
    public String input;

    LexerImplementation(@NotNull String input){
        this.currentChar = !input.isEmpty() ? input.charAt(0) : '\0' ;
        this.charPos = 0;
        this.linePos = 0;
        this.input = input;
    }
    /**
     * Метод продвижение кода.
     */
    void advance(){
        charPos++;
        //
        if (charPos < input.length()){currentChar = input.charAt(charPos);}else{currentChar = '\0';}
        //
        if (currentChar == '\n'){linePos++; charPos = 0;}
        if (currentChar == '\r'){charPos = 0;}
    }
    /**
     * Пропуск пустого пространства (пробелов)
     */
    void skipWhitespace(){if(currentChar == ' ' || currentChar == '\n'){advance();}}
    /**
     * Старый пропуск получение следующего токена
     */
    /* char peekNextChar(){if(currentChar == input.length() + 1){currentChar = input.charAt(charPos + 1);}return '\0';} */
    /**
     * Пропуск одиночного комментария
     */
    void skipComment(){if(currentChar == '#' && peek(1) == '#'){linePos++; charPos = 0;}}
    /**
     * Пропуск мульти-комментария начиная от (#*) и заканчивая (*#)
     * @throws RuntimeException если комментарий не был закрыт
     */
    void skipMltComment() {
        if (currentChar == '#' && peek(1) == '*') {advance(); /* # */advance(); /* * */
            while (!(currentChar == '*' && peek(1) == '#')) {
                if (currentChar == '\0') {throw new RuntimeException("Unclosed multiline comment");}advance();
            }advance(); /* * */advance(); /* # */
        }
    }
    /**
     * Получение следующих токенов (нескольких токенов)
     */
    char peek(int offset) {int pos = charPos + offset;if (pos < input.length()) {return input.charAt(pos);}return '\0';}
    /**
     * Проверяет, начинается ли документационный комментарий (#**./) и, если да,
     * считывает его полностью до конца (/**#), возвращая токен DOC_COMMENT.
     * @return Token типа EnumToken.DOC_COMMENT с текстом комментария
     * @throws RuntimeException если комментарий не закрыт до конца файла
     */
    boolean isDocCommentStart() {return currentChar == '#' && peek(1) == '*' && peek(2) == '*' && peek(3) == '/';}
    boolean isDocCommentEnd() {return currentChar == '/' && peek(1) == '*' && peek(2) == '*' && peek(3) == '#';}
    public Token readDocCommentToken() {
        if (!(currentChar == '#' && peek(1) == '*' && peek(2) == '*' && peek(3) == '/')) {return null;}
        int startLine = linePos;
        int startChar = charPos;
        advance(); advance(); advance(); advance();
        StringBuilder doc = new StringBuilder();
        while (!(currentChar == '/' && peek(1) == '*' && peek(2) == '*' && peek(3) == '#')) {
            if (currentChar == '\0') {throw new RuntimeException("Unclosed doc comment at " + startLine + ":" + startChar);}doc.append(currentChar);advance();}
        advance(); advance(); advance(); advance();
        return new Token(EnumToken.DOC_COMMENT, doc.toString(), startLine, startChar, linePos, charPos);
    }
    /**
     * Получение следующего токена для обработки.
     */
    public Token nextToken() {
        while (currentChar != '\0') {
            if (Character.isWhitespace(currentChar)) {advance();continue;}
            Token docToken = readDocCommentToken();
            if (docToken != null) return docToken;
            int startLine = linePos;
            int startChar = charPos;
            StringBuilder sb = new StringBuilder();
            while (currentChar != '\0' && !Character.isWhitespace(currentChar) && !isDocCommentStart()) {sb.append(currentChar);advance();}
            if (!sb.isEmpty()) {return new Token(EnumToken.IDENTIFIER, sb.toString(), startLine, startChar, linePos, charPos);}}
        return new Token(EnumToken.EOF, "", linePos, charPos, linePos, charPos);
    }
}
