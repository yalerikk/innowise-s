package by.yalerikk.task2.service.impl;

import by.yalerikk.task2.entity.impl.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MaxSentencesWithSameWordOperationTest {
    @Test
    void givenTextWithRepeatedWord_whenExecute_thenNoException() {
        Text text = createTextWithRepeatedWord();

        MaxSentencesWithSameWordOperation operation = new MaxSentencesWithSameWordOperation();

        assertDoesNotThrow(() -> operation.execute(text));
    }

    @Test
    void givenEmptyText_whenExecute_thenNoException() {
        Text text = new Text(new ArrayList<>());

        MaxSentencesWithSameWordOperation operation = new MaxSentencesWithSameWordOperation();

        assertDoesNotThrow(() -> operation.execute(text));
    }

    @Test
    void givenTextWithRepeatedWord_whenExecute_thenTextUnchanged() {
        Text original = createTextWithRepeatedWord();
        String originalString = original.toOriginalText();

        new MaxSentencesWithSameWordOperation().execute(original);

        assertEquals(originalString, original.toOriginalText());
    }

    private Text createTextWithRepeatedWord() {
        Lexeme word1 = createLexeme("apple");
        Lexeme word2 = createLexeme("banana");
        Lexeme word3 = createLexeme("apple,");
        Lexeme word4 = createLexeme("cherry");

        Sentence s1 = new Sentence(new ArrayList<>(Arrays.asList(word1, word2))); // apple banana
        Sentence s2 = new Sentence(new ArrayList<>(Arrays.asList(word3, word4))); // apple, cherry
        Sentence s3 = new Sentence(new ArrayList<>(Arrays.asList(word2, word4))); // banana cherry

        Paragraph p = new Paragraph(new ArrayList<>(Arrays.asList(s1, s2, s3)));
        return new Text(new ArrayList<>(List.of(p)));
    }

    private Lexeme createLexeme(String str) {
        List<Symbol> symbols = new ArrayList<>();
        for (char c : str.toCharArray()) {
            symbols.add(new Symbol(c));
        }
        return new Lexeme(symbols);
    }
}
