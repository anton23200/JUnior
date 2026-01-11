package parser;

import lexer.Lexer;
import lexer.Token;
import lexer.EnumToken;
import lexer.LexerImplementation;
import org.jetbrains.annotations.NotNull;

public class parserFlag {
    static class Parser {
        private final Lexer lexer;
        private Token current;

        Parser(@NotNull Lexer lexer){this.lexer = lexer;this.current = lexer.nextToken();}
        void consume(EnumToken type) {if (current.type != type){error("Expected " + type);}current = lexer.nextToken();}
        private void error(String message){throw new RuntimeException(message + " at " + current.startLine + ":" + current.startChar);}
        boolean match(EnumToken type){if (current.type == type) {current = lexer.nextToken();return true;}return false;}}

        static class FlagUseJUniorLanguageProgramPath{

        }
}
