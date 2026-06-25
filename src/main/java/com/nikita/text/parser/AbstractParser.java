package com.nikita.text.parser;


import com.nikita.text.entity.TextComponent;
import com.nikita.text.exception.TextException;

public abstract class AbstractParser implements GeneralParser{
    protected GeneralParser nextParser;

    public AbstractParser(){

    }
    public GeneralParser getNextParser() {
        return nextParser;
    }
    public AbstractParser(GeneralParser nextParser){
        this.nextParser = nextParser;
    }
    @Override
    public abstract TextComponent parse(String text) throws TextException;

}
