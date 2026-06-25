package com.nikita.text.comparator;

import com.nikita.text.entity.TextComponent;
import com.nikita.text.entity.TextComposite;
import java.util.Comparator;

public class ParagraphSentenceCountComparator implements Comparator<TextComponent> {
    @Override
    public int compare(TextComponent o1, TextComponent o2) {
        int size1 = ((TextComposite) o1).getChildren().size();
        int size2 = ((TextComposite) o2).getChildren().size();

        return Integer.compare(size1, size2);
    }
}