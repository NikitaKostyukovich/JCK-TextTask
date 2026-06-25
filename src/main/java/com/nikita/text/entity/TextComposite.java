package com.nikita.text.entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TextComposite implements TextComponent{
    private List<TextComponent> components;
    private ComponentType type;
    public TextComposite(ComponentType type){
        this.components = new ArrayList<>();
        this.type = type;
    }
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();

        String delimiter = switch (type) {
            case TEXT -> "\n";
            case PARAGRAPH -> " ";
            case SENTENCE -> " ";
            default -> "";
        };
        for(int i = 0; i < components.size(); i++){
            sb.append(components.get(i).toString());
            if(i < components.size()-1){
                sb.append(delimiter);
            }
        }
        return sb.toString();
    }
    @Override
    public ComponentType getType(){
        return this.type;
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        TextComposite other = (TextComposite) o;
        if(components != null){
            if (!components.equals(other.components)) {
                return false;
            }
        } else {
            if (other.components != null) {
                return false;
            }
        }

        return type == other.type;

    }
    @Override
    public int hashCode() {
        int result = 0;
        if (components != null) {
            result = components.hashCode();
        }

        int typeHash = 0;
        if (type != null) {
            typeHash = type.hashCode();
        }

        result = 31 * result + typeHash;
        return result;
    }
    public void add(TextComponent component){
        if (component != null) {
            this.components.add(component);
        }
    }
    public List<TextComponent> getChildren() {
        return List.copyOf(this.components);
    }


}
