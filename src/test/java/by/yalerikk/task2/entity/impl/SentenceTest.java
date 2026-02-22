package by.yalerikk.task2.entity.impl;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SentenceTest {

    @Test
    void givenSentenceWithLexemes_whenToOriginalText_thenReturnsLexemesSeparatedBySpace() {
        Lexeme l1 = createLexeme("Hello");
        Lexeme l2 = createLexeme("world!");
        Sentence sentence = new Sentence(Arrays.asList(l1, l2));

        String result = sentence.toOriginalText();

        assertEquals("Hello world!", result);
    }

    @Test
    void givenSentenceWithOneLexeme_whenToOriginalText_thenReturnsThatLexeme() {
        Lexeme l1 = createLexeme("Hello");
        Sentence sentence = new Sentence(List.of(l1));

        String result = sentence.toOriginalText();

        assertEquals("Hello", result);
    }

    @Test
    void givenEmptySentence_whenToOriginalText_thenReturnsEmptyString() {
        Sentence sentence = new Sentence(new ArrayList<>());

        String result = sentence.toOriginalText();

        assertEquals("", result);
    }

    @Test
    void givenSentenceWithLexemes_whenGetSymbolCount_thenReturnsSumOfSymbols() {
        Lexeme l1 = createLexeme("Hi"); // 2
        Lexeme l2 = createLexeme("!");  // 1
        Sentence sentence = new Sentence(Arrays.asList(l1, l2));

        int count = sentence.getSymbolCount();

        assertEquals(3, count);
    }

    @Test
    void givenSentence_whenSetLexemes_thenLexemesAreUpdated() {
        Lexeme oldLex = createLexeme("Old");
        Sentence sentence = new Sentence(new ArrayList<>(List.of(oldLex)));
        Lexeme newLex = createLexeme("New");

        sentence.setLexemes(List.of(newLex));

        assertEquals(1, sentence.getLexemes().size());
        assertEquals("New", sentence.getLexemes().get(0).toOriginalText());
    }

    private Lexeme createLexeme(String str) {
        List<Symbol> symbols = new ArrayList<>();
        for (char c : str.toCharArray()) {
            symbols.add(new Symbol(c));
        }
        return new Lexeme(symbols);
    }
}
