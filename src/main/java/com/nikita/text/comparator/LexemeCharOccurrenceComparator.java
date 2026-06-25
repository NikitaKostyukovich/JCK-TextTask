package com.nikita.text.comparator;

import com.nikita.text.entity.TextComponent;
import java.util.Comparator;

public class LexemeCharOccurrenceComparator implements Comparator<TextComponent> {
    private final char targetChar;

    public LexemeCharOccurrenceComparator(char targetChar) {
        this.targetChar = Character.toLowerCase(targetChar);
    }

    @Override
    public int compare(TextComponent o1, TextComponent o2) {
        String str1 = o1.toString().toLowerCase();
        String str2 = o2.toString().toLowerCase();

        int count1 = countOccurrences(str1, targetChar);
        int count2 = countOccurrences(str2, targetChar);

        if (count1 != count2) {
            return Integer.compare(count2, count1);
        }

        return str1.compareTo(str2);
    }

    private int countOccurrences(String text, char ch) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ch) {
                count++;
            }
        }
        return count;
    }
}