package com.nikita.text.reader;

import com.nikita.text.exception.TextException;

public interface TextReader {
    String readText(String filePath) throws TextException;

}
