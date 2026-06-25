package com.nikita.text.service.impl;

import com.nikita.text.comparator.LexemeCharOccurrenceComparator;
import com.nikita.text.comparator.ParagraphSentenceCountComparator;
import com.nikita.text.comparator.WordLengthComparator;
import com.nikita.text.entity.TextComponent;
import com.nikita.text.entity.TextComposite;
import com.nikita.text.exception.TextException;
import com.nikita.text.service.TextService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class TextServiceImpl implements TextService {
    private static final Logger logger = LogManager.getLogger(TextServiceImpl.class);

    @Override
    public List<TextComponent> sortParagraphsBySentenceCount(TextComponent textComponent) throws TextException {
        if (textComponent == null) {
            throw new TextException("Text component for sorting cannot be null.");
        }

        try {
            TextComposite textComposite = (TextComposite) textComponent;
            List<TextComponent> listOfParagraphs = new ArrayList<>(textComposite.getChildren());
            logger.info("Sorting started. Total paragraphs to sort: {}", listOfParagraphs.size());
            listOfParagraphs.sort(new ParagraphSentenceCountComparator());
            logger.info("Paragraphs successfully sorted by sentence count.");
            return listOfParagraphs;

        } catch (Exception e) {
            logger.error("Error during paragraph sorting", e);
            throw new TextException("Failed to sort paragraphs by sentence count.", e);
        }
    }
    @Override
    public List<TextComponent> sortWordsInSentencesByLength(TextComponent textComponent) throws TextException {
        if (textComponent == null) {
            throw new TextException("Component cannot be null");
        }

        List<TextComponent> allSentences = new ArrayList<>();
        try {
            TextComposite text = (TextComposite) textComponent;
            int sentenceCounter = 0;
            for (TextComponent paragraph : text.getChildren()) {
                TextComposite paragraphComposite = (TextComposite) paragraph;

                for (TextComponent sentence : paragraphComposite.getChildren()) {
                    TextComposite sentenceComposite = (TextComposite) sentence;

                    List<TextComponent> words = new ArrayList<>(sentenceComposite.getChildren());

                    words.sort(new WordLengthComparator());

                    allSentences.add(sentenceComposite);
                    sentenceCounter++;
                }
            }
            logger.info("Successfully sorted words inside {} sentences across the text.", sentenceCounter);
            return allSentences;

        } catch (Exception e) {
            logger.error("Error during sorting words in sentences", e);
            throw new TextException("Failed to sort words", e);
        }
    }
    @Override
    public List<TextComponent> sortLexemesByCharOccurrence(TextComponent textComponent, char character) throws TextException {
        if (textComponent == null) {
            throw new TextException("Component cannot be null");
        }

        List<TextComponent> allLexemes = new ArrayList<>();
        try {
            TextComposite text = (TextComposite) textComponent;

            for (TextComponent paragraph : text.getChildren()) {
                TextComposite paragraphComposite = (TextComposite) paragraph;

                for (TextComponent sentence : paragraphComposite.getChildren()) {
                    TextComposite sentenceComposite = (TextComposite) sentence;

                    allLexemes.addAll(sentenceComposite.getChildren());
                }
            }
            logger.info("Extracted {} total lexemes. Starting sort by occurrence of char: '{}'", allLexemes.size(), character);
            allLexemes.sort(new LexemeCharOccurrenceComparator(character));
            logger.info("Lexemes sorting by char '{}' successfully finished.", character);
            return allLexemes;

        } catch (Exception e) {
            logger.error("Error during sorting lexemes by char occurrence", e);
            throw new TextException("Failed to sort lexemes", e);
        }
    }
}