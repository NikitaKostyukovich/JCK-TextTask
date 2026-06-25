package com.nikita.text.parser.impl;

import com.nikita.text.entity.ComponentType;
import com.nikita.text.entity.TextComponent;
import com.nikita.text.entity.TextComposite;
import com.nikita.text.exception.TextException;
import com.nikita.text.parser.AbstractParser;
import com.nikita.text.pattern.ParserPattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TextParser extends AbstractParser {
    private static final Logger logger = LogManager.getLogger(TextParser.class);
    public TextParser(AbstractParser nextParser){
        super(nextParser);
    }
    @Override
    public TextComponent parse(String text) throws TextException {
        logger.info("Parsing text into paragraphs");
        if (text == null) {
            throw new TextException("Text for parsing is null");
        }
        TextComposite textComposite = new TextComposite(ComponentType.TEXT);
        try {
           String[] paragraphs = text.split(ParserPattern.PARAGRAPH_PATTERN);
           for(String paragraph : paragraphs) {
               if (!paragraph.isBlank()) {
                   if(getNextParser() != null) {
                       textComposite.add(getNextParser().parse(paragraph.trim()));
                   }else{
                       textComposite.add(new TextComposite(ComponentType.PARAGRAPH));
                   }
               }
           }
            return textComposite;
        }catch (Exception e) {
            logger.error("Error during paragraph parsing");
            throw new TextException("Failed to parse text into paragraphs", e);
        }
    }
}
