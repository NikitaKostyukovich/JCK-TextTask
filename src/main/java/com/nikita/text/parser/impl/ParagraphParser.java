package com.nikita.text.parser.impl;

import com.nikita.text.entity.ComponentType;
import com.nikita.text.entity.TextComponent;
import com.nikita.text.entity.TextComposite;
import com.nikita.text.exception.TextException;
import com.nikita.text.parser.AbstractParser;
import com.nikita.text.pattern.ParserPattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ParagraphParser extends AbstractParser {
    private static final Logger logger = LogManager.getLogger(ParagraphParser.class);
    public ParagraphParser(AbstractParser nextParser){
        super(nextParser);
    }
    @Override
    public TextComponent parse(String text) throws TextException {
        logger.info("Parsing paragraphs into sentences");
        if(text == null){
            throw new TextException("Paragraph for parsing is null");
        }
        TextComposite paragraphComposite = new TextComposite(ComponentType.PARAGRAPH);
        try{
            String[] sentences = text.split(ParserPattern.SENTENCE_PATTERN);
            for(String sentence : sentences){
                if(!sentence.isBlank()){
                    if(getNextParser() != null){
                        paragraphComposite.add(getNextParser().parse(sentence.trim()));
                    }else{
                        paragraphComposite.add(new TextComposite(ComponentType.SENTENCE));
                    }
                }
            }
        }catch(Exception e){
            logger.error("Error during sentence parsing");
            throw new TextException("Failed to parse paragraph into sentences", e);
        }
        return paragraphComposite;
    }
}
