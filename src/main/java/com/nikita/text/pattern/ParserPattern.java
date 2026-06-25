package com.nikita.text.pattern;

public class ParserPattern {
    private ParserPattern(){}
    public static final String PARAGRAPH_PATTERN = "(\\r?\\n)+";
    public static final String SENTENCE_PATTERN = "(?<=[.!?])\\s+";
    public static final String LEXEME_PATTERN = "\\s+";
    public static final String CHARACTER_PATTERN = "[\\p{L}\\d]+|[\\p{Punct}]";
}
