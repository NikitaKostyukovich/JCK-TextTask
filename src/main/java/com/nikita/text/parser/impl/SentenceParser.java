package com.nikita.text.parser.impl;

import com.nikita.text.entity.ComponentType;
import com.nikita.text.entity.TextComponent;
import com.nikita.text.entity.TextComposite;
import com.nikita.text.exception.TextException;
import com.nikita.text.parser.AbstractParser;
import com.nikita.text.pattern.ParserPattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class SentenceParser extends AbstractParser {
    private static final Logger logger = LogManager.getLogger(SentenceParser.class);

    public SentenceParser(AbstractParser nextParser) {
        super(nextParser);
    }

    @Override
    public TextComponent parse(String text) throws TextException {
        logger.info("Parsing sentence into lexemes");

        if (text == null) {
            throw new TextException("Sentence for parsing is null");
        }

        TextComposite sentenceComposite = new TextComposite(ComponentType.SENTENCE);

        try {
            String[] lexemes = text.split(ParserPattern.LEXEME_PATTERN);

            for (String lexeme : lexemes) {
                if (!lexeme.isBlank()) {
                    if (getNextParser() != null) {
                        sentenceComposite.add(getNextParser().parse(lexeme.trim()));
                    } else {
                        sentenceComposite.add(new TextComposite(ComponentType.LEXEME));
                    }
                }
            }
        } catch (Exception e) {
            logger.error("Error during lexeme parsing", e);
            throw new TextException("Failed to parse sentence into lexemes", e);
        }

        return sentenceComposite;
    }
}