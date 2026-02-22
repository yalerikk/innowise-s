package by.yalerikk.task2.entity.impl;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ParagraphTest {

    @Test
    void givenParagraphWithSentences_whenToOriginalText_thenReturnsSentencesSeparatedBySpace() {
        Sentence s1 = createSentence("Hello world");
        Sentence s2 = createSentence("How are you?");
        Paragraph paragraph = new Paragraph(Arrays.asList(s1, s2));

        String result = paragraph.toOriginalText();

        assertEquals("Hello world How are you?", result);
    }

    @Test
    void givenParagraphWithOneSentence_whenToOriginalText_thenReturnsThatSentence() {
        Sentence s1 = createSentence("Just one sentence.");
        Paragraph paragraph = new Paragraph(List.of(s1));

        String result = paragraph.toOriginalText();

        assertEquals("Just one sentence.", result);
    }

    @Test
    void givenEmptyParagraph_whenToOriginalText_thenReturnsEmptyString() {
        Paragraph paragraph = new Paragraph(new ArrayList<>());

        String result = paragraph.toOriginalText();

        assertEquals("", result);
    }

    @Test
    void givenParagraphWithSentences_whenGetSymbolCount_thenReturnsSumOfSymbols() {
        Sentence s1 = createSentence("Hi"); // H i = 2
        Sentence s2 = createSentence("Bye"); // B y e = 3
        Paragraph paragraph = new Paragraph(Arrays.asList(s1, s2));

        int count = paragraph.getSymbolCount();

        assertEquals(5, count);
    }

    @Test
    void givenParagraph_whenSetSentences_thenSentencesAreUpdated() {
        Sentence oldS = createSentence("Old");
        Paragraph paragraph = new Paragraph(new ArrayList<>(List.of(oldS)));
        Sentence newS = createSentence("New");

        paragraph.setSentences(List.of(newS));

        assertEquals(1, paragraph.getSentences().size());
        assertEquals("New", paragraph.getSentences().get(0).toOriginalText());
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
