package by.yalerikk.task2.util;

public final class RegexPatterns {
    public static final String PARAGRAPH_SPLIT = "\\R+"; // \n, \r, \nr
    public static final String SENTENCE_SPLIT = "(?<=[.!?])\\s+"; // after punctuation + whitespace
    public static final String LEXEME_SPLIT = "\\s+";

    private RegexPatterns() {}
}
