package com.nikita.text.comparator;

import com.nikita.text.entity.TextComponent;
import java.util.Comparator;

public class WordLengthComparator implements Comparator<TextComponent> {
    @Override
    public int compare(TextComponent o1, TextComponent o2) {
        return Integer.compare(o1.toString().length(), o2.toString().length());
    }
}