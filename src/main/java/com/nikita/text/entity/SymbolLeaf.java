package com.nikita.text.entity;

public class SymbolLeaf implements TextComponent{
    private char symbol;
    private ComponentType type;
    public SymbolLeaf(char symbol, ComponentType type){
        this.symbol = symbol;
        this.type = type;
    }
    @Override
    public ComponentType getType(){
        return this.type;
    }
    @Override
    public String toString(){
        return Character.toString(symbol);
    }
}
