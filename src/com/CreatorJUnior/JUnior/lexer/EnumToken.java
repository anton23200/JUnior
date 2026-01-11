/**
 * @author: CreatorJUnior
 * @version: 1.0.0
 */
package lexer;

public enum EnumToken {
    /** Base |
     * База
     */
        EOF(""),
        IDENTIFIER(""),
        NUMBER(""),
        DOC_COMMENT(""),
    /** Base words |
     * Базовые слова
     */
        /** * void |
         * Слова обозначающие пустоту или ничего
         */
        NULL("null"),
        NONE("none"),
        VOID("void"),
        ZERO("zero"),
        /** * class |
         * Слова для обозначения классов, функций, и т.д.
         */
        Class("class"),
        Function("func"),
        Interface("interface"),
        InteractiveClass("Iclass"),
        InteractiveFunction("Ifunc"),
        Record("record"),
        RecordForFile("record!"),
        APIClass("APIclass"),
        APIInterface("APIinterface"),
        /** * space |
         * Слова обозначающие пространства.
         */
        Workspace("workspace"),
        Dataspace("dataspace"),
        Codespace("codespace"),
        Namespace("namespace"),
        /** * if |
         * Слова обозначающие циклы.
         */
        If("if"),
        Else("else"),
        While("while"),
        DoWhile("do-while"),
        DoIf("do-if"),
        For("for"),
        DoFor("do-for"),
        /** * re && RE ... |
          Слова с припиской re && RE.
         */
        RETURN("return"),
        REVERSE("reverse"),
        UpReset("Reset"),
        UpReget("Reget"),
        DownReset("reset"),
        DownReget("reget"),
        /** panic |
         * Паника кода.
         */
        Panic("panic"),
        PanicCode("panicCode"),
        PanicInfo("panicInfo"),
        /** Info |
         * Слова информации.
         */
        DownLineInfo("_Info"),
        DownLineInfoData("_InfoData"),
        /** Data |
         * Слова для хранения и использование данных.
         */
        Data("data"),
        Cache("cache"),
        Hache("hache"),
        /** * base |
         * База
         */
    /** #-words |
     * Слова начинающиеся со знака # и используемые как внутренние значения или правила.
     */
        GridPanic("#[Panic]"),
        GridNoMain("#[no_main]"),
        GridNoUril("#[no_uril]"),
        GridNoSTD("#[no_std]"),
        GridImport("#[import]"),
    /** Exotic words
     *
     */
    /**
     * Symbol
     */
        LParen("("),
        RParen(")"),
    ;

    private final String value;
    EnumToken(String value){this.value = value;}
}
