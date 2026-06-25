package com.nikita.text.parser.impl;

import com.nikita.text.entity.ComponentType;
import com.nikita.text.entity.SymbolLeaf;
import com.nikita.text.entity.TextComponent;
import com.nikita.text.entity.TextComposite;
import com.nikita.text.exception.TextException;
import com.nikita.text.parser.AbstractParser;
import com.nikita.text.pattern.ParserPattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LexemeParser extends AbstractParser {
    private static final Logger logger = LogManager.getLogger(LexemeParser.class);
    public LexemeParser(AbstractParser nextParser){
        super(nextParser);
    }
    @Override
    public TextComponent parse(String text) throws TextException {
        logger.info("Parsing lexemes into words and chars");
        TextComposite lexemeComposite = new TextComposite(ComponentType.LEXEME);
        Pattern pattern = Pattern.compile(ParserPattern.CHARACTER_PATTERN);
        Matcher matcher = pattern.matcher(text);
        try {
            while (matcher.find()) {
                String foundedPart = matcher.group();
                if (Character.isLetterOrDigit(foundedPart.charAt(0))) {
                    TextComponent wordComponent = new TextComposite(ComponentType.WORD);
                    if (getNextParser() != null) {
                       lexemeComposite.add(getNextParser().parse(foundedPart));
                    }else{
                        lexemeComposite.add(wordComponent);
                    }
                }else{
                    char punctuation = foundedPart.charAt(0);
                    TextComponent symbolLeaf = new SymbolLeaf(punctuation, ComponentType.PUNCTUATION);
                    lexemeComposite.add(symbolLeaf);
                }
            }
            return lexemeComposite;
        }catch(Exception e){
            logger.error("Error during word parsing");
            throw new TextException("Failed to parse word into symbols", e);
        }
    }
}
