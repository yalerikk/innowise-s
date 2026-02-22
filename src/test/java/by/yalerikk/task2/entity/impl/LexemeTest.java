package by.yalerikk.task2.entity.impl;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class LexemeTest {
    @Test
    void givenLexemeWithSymbols_whenToOriginalText_thenReturnsConcatenatedSymbols() {
        List<Symbol> symbols = Arrays.asList(new Symbol('H'), new Symbol('e'), new Symbol('l'), new Symbol('l'), new Symbol('o'));
        Lexeme lexeme = new Lexeme(symbols);

        String result = lexeme.toOriginalText();

        assertEquals("Hello", result);
    }

    @Test
    void givenLexemeWithSymbols_whenGetSymbolCount_thenReturnsNumberOfSymbols() {
        List<Symbol> symbols = Arrays.asList(new Symbol('H'), new Symbol('i'));
        Lexeme lexeme = new Lexeme(symbols);

        int count = lexeme.getSymbolCount();

        assertEquals(2, count);
    }

    @Test
    void givenLexemeWithLettersAndPunctuation_whenGetWord_thenReturnsOnlyLettersLowercase() {
        List<Symbol> symbols = Arrays.asList(new Symbol('H'), new Symbol('e'), new Symbol('l'), new Symbol('l'), new Symbol('o'), new Symbol(','));
        Lexeme lexeme = new Lexeme(symbols);

        String word = lexeme.getWord();

        assertEquals("hello", word);
    }

    @Test
    void givenLexemeWithNoLetters_whenGetWord_thenReturnsEmptyString() {
        List<Symbol> symbols = Arrays.asList(new Symbol('1'), new Symbol('2'), new Symbol('3'));
        Lexeme lexeme = new Lexeme(symbols);

        String word = lexeme.getWord();

        assertEquals("", word);
    }

    @Test
    void givenEmptyLexeme_whenGetWord_thenReturnsEmptyString() {
        Lexeme lexeme = new Lexeme(new ArrayList<>());

        String word = lexeme.getWord();

        assertEquals("", word);
    }

    @Test
    void givenLexeme_whenSetSymbols_thenSymbolsAreUpdated() {
        List<Symbol> original = Arrays.asList(new Symbol('A'));
        Lexeme lexeme = new Lexeme(original);
        List<Symbol> newSymbols = Arrays.asList(new Symbol('B'), new Symbol('C'));

        lexeme.setSymbols(newSymbols);

        assertEquals(newSymbols, lexeme.getSymbols());
        assertEquals("BC", lexeme.toOriginalText());
    }
}
