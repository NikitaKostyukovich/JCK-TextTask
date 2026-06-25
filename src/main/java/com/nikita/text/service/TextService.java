package com.nikita.text.service;

import com.nikita.text.entity.TextComponent;
import com.nikita.text.exception.TextException;
import java.util.List;

public interface TextService {

    List<TextComponent> sortParagraphsBySentenceCount(TextComponent textComponent) throws TextException;

    List<TextComponent> sortWordsInSentencesByLength(TextComponent textComponent) throws TextException;

    List<TextComponent> sortLexemesByCharOccurrence(TextComponent textComponent, char character) throws TextException;
}