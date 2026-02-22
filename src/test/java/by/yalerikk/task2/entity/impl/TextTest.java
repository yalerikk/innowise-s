package by.yalerikk.task2.entity.impl;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TextTest {
    @Test
    void givenTextWithParagraphs_whenToOriginalText_thenReturnsParagraphsSeparatedByNewline() {
        Paragraph p1 = createParagraph("First paragraph.");
        Paragraph p2 = createParagraph("Second paragraph.");
        Text text = new Text(Arrays.asList(p1, p2));

        String result = text.toOriginalText();

        assertEquals("First paragraph.\nSecond paragraph.", result);
    }

    @Test
    void givenTextWithOneParagraph_whenToOriginalText_thenReturnsThatParagraph() {
        Paragraph p1 = createParagraph("Only one.");
        Text text = new Text(List.of(p1));

        String result = text.toOriginalText();

        assertEquals("Only one.", result);
    }

    @Test
    void givenEmptyText_whenToOriginalText_thenReturnsEmptyString() {
        Text text = new Text(new ArrayList<>());

        String result = text.toOriginalText();

        assertEquals("", result);
    }

    @Test
    void givenTextWithParagraphs_whenGetSymbolCount_thenReturnsSumOfSymbols() {
        Paragraph p1 = createParagraph("Hi"); // H i = 2
        Paragraph p2 = createParagraph("Bye"); // B y e = 3
        Text text = new Text(Arrays.asList(p1, p2));

        int count = text.getSymbolCount();

        assertEquals(5, count);
    }

    @Test
    void givenText_whenSetParagraphs_thenParagraphsAreUpdated() {
        Paragraph oldP = createParagraph("Old");
        Text text = new Text(new ArrayList<>(List.of(oldP)));
        Paragraph newP = createParagraph("New");

        text.setParagraphs(List.of(newP));

        assertEquals(1, text.getParagraphs().size());
        assertEquals("New", text.getParagraphs().get(0).toOriginalText());
    }

    private Paragraph createParagraph(String text) {
        Sentence sentence = createSentence(text);
        return new Paragraph(List.of(sentence));
    }

    private Sentence createSentence(String text) {
        List<Lexeme> lexemes = new ArrayList<>();
        for (String word : text.split(" ")) {
            List<Symbol> symbols = new ArrayList<>();
            for (char c : word.toCharArray()) {
                symbols.add(new Symbol(c));
            }
            lexemes.add(new Lexeme(symbols));
        }
        return new Sentence(lexemes);
    }
}
