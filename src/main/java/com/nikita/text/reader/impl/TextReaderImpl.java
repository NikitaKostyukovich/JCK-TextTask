package com.nikita.text.reader.impl;

import com.nikita.text.exception.TextException;
import com.nikita.text.reader.TextReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TextReaderImpl implements TextReader {
    private static final Logger logger = LogManager.getLogger(TextReaderImpl.class);
    @Override
    public String readText(String filePath) throws TextException{
        logger.info("Attempting to read file at path: {}", filePath);
        try{
            return Files.readString(Path.of(filePath));
        }catch(IOException e){
            logger.error("Error while reading file");
            throw new TextException("Error while reading file", e);
        }
    }
}
