package com.booleanuk.core;

import java.util.HashMap;
import java.util.Map;

public class Scrabble {
    Map<Character, Integer> letterScores;

    public Scrabble(String s) {
        Alphabet a = new EnglishAlphabet();
        Alphabet b = new GreekAlphabet();
        Alphabet c = new RussianAlphabet();

        if(s.isEmpty())
            this.letterScores = a.getLetterScores();

        else
            this.letterScores =
                  a.containsLetter(s) ? a.getLetterScores()
                : b.containsLetter(s) ? b .getLetterScores()
                : c.getLetterScores();
    }

    public int score(String word) {
        int total = 0;

        for (char ch : word.toCharArray()) {
            if (this.letterScores.containsKey(ch)) {
                int score = this.letterScores.get(ch);
                total += score;
            }
        }

        return total;
    }
}
