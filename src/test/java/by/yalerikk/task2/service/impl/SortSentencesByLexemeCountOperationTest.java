package by.yalerikk.task2.service.impl;

import by.yalerikk.task2.entity.impl.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SortSentencesByLexemeCountOperationTest {
    @Test
    void givenTextWithSentences_whenOperationExecuted_thenNoException() {
        Text text = createTestText();

        SortSentencesByLexemeCountOperation operation = new SortSentencesByLexemeCountOperation();

        assertDoesNotThrow(() -> operation.execute(text));
    }

    private Text createTestText() {
        Lexeme lex1 = createLexeme("Hello");
        Lexeme lex2 = createLexeme("world");
        Lexeme lex3 = createLexeme("!");
        Lexeme lex4 = createLexeme("I");
        Lexeme lex5 = createLexeme("love");
        Lexeme lex6 = createLexeme("you");
        Lexeme lex7 = createLexeme(".");

        Sentence s1 = new Sentence(new ArrayList<>(Arrays.asList(lex1, lex2, lex3)));
        Sentence s2 = new Sentence(new ArrayList<>(Arrays.asList(lex4, lex5, lex6, lex7)));
        Sentence s3 = new Sentence(new ArrayList<>(Arrays.asList(lex1, lex2)));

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
