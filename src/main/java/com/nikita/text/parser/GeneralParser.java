package com.nikita.text.parser;

import com.nikita.text.entity.TextComponent;
import com.nikita.text.exception.TextException;

public interface GeneralParser {
    TextComponent parse(String text) throws TextException;
}
