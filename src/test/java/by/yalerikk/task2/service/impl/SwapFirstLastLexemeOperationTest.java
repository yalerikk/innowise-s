package by.yalerikk.task2.service.impl;

import by.yalerikk.task2.entity.impl.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SwapFirstLastLexemeOperationTest {

    @Test
    void givenSentenceWithTwoLexemes_whenSwapExecuted_thenLexemesSwapped() {
        Lexeme first = createLexeme("Hello");
        Lexeme last = createLexeme("world!");
        Sentence sentence = new Sentence(new ArrayList<>(Arrays.asList(first, last)));
        Paragraph p = new Paragraph(new ArrayList<>(List.of(sentence)));
        Text text = new Text(new ArrayList<>(List.of(p)));

        new SwapFirstLastLexemeOperation().execute(text);

        assertEquals("world!", sentence.getLexemes().get(0).toOriginalText());
        assertEquals("Hello", sentence.getLexemes().get(1).toOriginalText());
    }

    @Test
    void givenSentenceWithThreeLexemes_whenSwapExecuted_thenFirstAndLastSwapped() {
        Lexeme first = createLexeme("I");
        Lexeme middle = createLexeme("love");
        Lexeme last = createLexeme("you.");
        Sentence sentence = new Sentence(new ArrayList<>(Arrays.asList(first, middle, last)));
        Text text = new Text(new ArrayList<>(List.of(new Paragraph(new ArrayList<>(List.of(sentence))))));

        new SwapFirstLastLexemeOperation().execute(text);

        assertEquals("you.", sentence.getLexemes().get(0).toOriginalText());
        assertEquals("love", sentence.getLexemes().get(1).toOriginalText());
        assertEquals("I", sentence.getLexemes().get(2).toOriginalText());
    }

    @Test
    void givenSentenceWithOneLexeme_whenSwapExecuted_thenUnchanged() {
        Lexeme only = createLexeme("Hello");
        Sentence sentence = new Sentence(new ArrayList<>(List.of(only)));
        Text text = new Text(new ArrayList<>(List.of(new Paragraph(new ArrayList<>(List.of(sentence))))));

        new SwapFirstLastLexemeOperation().execute(text);

        assertEquals(1, sentence.getLexemes().size());
        assertEquals("Hello", sentence.getLexemes().get(0).toOriginalText());
    }

    @Test
    void givenMultipleSentences_whenSwapExecuted_thenAllSwappedCorrectly() {
        Lexeme a1 = createLexeme("A");
        Lexeme b1 = createLexeme("B");
        Lexeme c1 = createLexeme("C.");
        Sentence s1 = new Sentence(new ArrayList<>(Arrays.asList(a1, b1, c1)));

        Lexeme a2 = createLexeme("X");
        Lexeme b2 = createLexeme("Y");
        Sentence s2 = new Sentence(new ArrayList<>(Arrays.asList(a2, b2)));

        Paragraph p = new Paragraph(new ArrayList<>(Arrays.asList(s1, s2)));
        Text text = new Text(new ArrayList<>(List.of(p)));

        new SwapFirstLastLexemeOperation().execute(text);

        assertEquals("C.", s1.getLexemes().get(0).toOriginalText());
        assertEquals("B", s1.getLexemes().get(1).toOriginalText());
        assertEquals("A", s1.getLexemes().get(2).toOriginalText());

        assertEquals("Y", s2.getLexemes().get(0).toOriginalText());
        assertEquals("X", s2.getLexemes().get(1).toOriginalText());
    }

    private Lexeme createLexeme(String str) {
        List<Symbol> symbols = new ArrayList<>();
        for (char c : str.toCharArray()) {
            symbols.add(new Symbol(c));
        }
        return new Lexeme(symbols);
    }
}
