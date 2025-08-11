package com.booleanuk.core;

import java.util.Map;

public class Scrabble {
    private Map<Character, Integer> letterScores;

    public Scrabble(AlphabetInterface alphabet) {
        this.letterScores = alphabet.getLetterScores();
    }

    public int score(String word) {
        int total = 0;

        for (char ch : word.toCharArray()) {
            if (this.letterScores.containsKey(ch)) {
                total += this.letterScores.get(ch);
            }
        }

        return total;
    }
}
