package com.nikita.text.parser.impl;

import com.nikita.text.entity.ComponentType;
import com.nikita.text.entity.SymbolLeaf;
import com.nikita.text.entity.TextComponent;
import com.nikita.text.entity.TextComposite;
import com.nikita.text.exception.TextException;
import com.nikita.text.parser.AbstractParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class WordParser extends AbstractParser {
    private static final Logger logger = LogManager.getLogger(WordParser.class);
    public WordParser(AbstractParser nextParser){
        super(nextParser);
    }
    @Override
    public TextComponent parse(String text) throws TextException {
        logger.info("Parsing word into chars");
        if (text == null) {
            throw new TextException("Word for parsing is null");
        };
        TextComposite wordComposite = new TextComposite(ComponentType.WORD);
        try {
            for (char ch : text.toCharArray()) {
                if (Character.isLetter(ch)) {
                    wordComposite.add(new SymbolLeaf(ch, ComponentType.LETTER));
                } else {
                    wordComposite.add(new SymbolLeaf(ch, ComponentType.DIGIT));
                }
            }
            return wordComposite;
        }catch (Exception e){
            logger.error("Error during parsing word");
            throw new TextException("Error during parsing word", e);
        }
    }
}
