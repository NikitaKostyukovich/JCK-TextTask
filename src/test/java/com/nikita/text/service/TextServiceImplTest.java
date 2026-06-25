package com.nikita.text.service;

import com.nikita.text.entity.TextComponent;
import com.nikita.text.exception.TextException;
import com.nikita.text.parser.*;
import com.nikita.text.parser.impl.*;
import com.nikita.text.service.impl.TextServiceImpl;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TextServiceImplTest {

    private static String inputRawText;
    private AbstractParser parserChain;
    private TextService textService;
    private TextComponent parsedTextComponent;

    @BeforeAll
    static void loadTestData() throws IOException {

        inputRawText = Files.readString(Paths.get("data/data.txt"));
    }

    @BeforeEach
    void setUp() throws TextException {
        textService = new TextServiceImpl();


        WordParser wordParser = new WordParser(null);
        LexemeParser lexemeParser = new LexemeParser(wordParser);
        SentenceParser sentenceParser = new SentenceParser(lexemeParser);
        ParagraphParser paragraphParser = new ParagraphParser(sentenceParser);
        TextParser textParser = new TextParser(paragraphParser);

        this.parserChain = textParser;

        parsedTextComponent = parserChain.parse(inputRawText);
    }

    @Test
    void testParserChainNotNull() {
        assertNotNull(parsedTextComponent, "Parsed text component should not be null");
    }

    @Test
    void testSortParagraphsBySentenceCount() throws TextException {
        List<TextComponent> sortedParagraphs = textService.sortParagraphsBySentenceCount(parsedTextComponent);

        assertNotNull(sortedParagraphs, "Result list should not be null");
        assertFalse(sortedParagraphs.isEmpty(), "Result list should contain paragraphs");

        for (int i = 0; i < sortedParagraphs.size() - 1; i++) {
            int currentSize = ((com.nikita.text.entity.TextComposite) sortedParagraphs.get(i)).getChildren().size();
            int nextSize = ((com.nikita.text.entity.TextComposite) sortedParagraphs.get(i + 1)).getChildren().size();

            assertTrue(currentSize <= nextSize,
                    String.format("Paragraph sorting failed at index %d: %d > %d", i, currentSize, nextSize));
        }
    }

    @Test
    void testSortWordsInSentencesByLength() throws TextException {
        List<TextComponent> sentences = textService.sortWordsInSentencesByLength(parsedTextComponent);

        assertNotNull(sentences, "Result list should not be null");
        assertFalse(sentences.isEmpty(), "Result list should contain sentences");

        assertDoesNotThrow(() -> textService.sortWordsInSentencesByLength(parsedTextComponent));
    }

    @Test
    void testSortLexemesByCharOccurrence() throws TextException {
        char targetChar = 'а';

        List<TextComponent> sortedLexemes = textService.sortLexemesByCharOccurrence(parsedTextComponent, targetChar);

        assertNotNull(sortedLexemes, "Result list should not be null");
        assertFalse(sortedLexemes.isEmpty(), "Result list should contain lexemes");

        assertDoesNotThrow(() -> textService.sortLexemesByCharOccurrence(parsedTextComponent, targetChar));
    }

    @Test
    void testServiceThrowsExceptionOnNullInput() {
        assertThrows(TextException.class, () -> textService.sortParagraphsBySentenceCount(null));
        assertThrows(TextException.class, () -> textService.sortWordsInSentencesByLength(null));
        assertThrows(TextException.class, () -> textService.sortLexemesByCharOccurrence(null, 'a'));
    }
}