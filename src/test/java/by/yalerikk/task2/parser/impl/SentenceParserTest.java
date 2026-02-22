package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.entity.impl.Sentence;
import by.yalerikk.task2.exception.ProjectException;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SentenceParserTest {

    @Test
    void givenSentenceParentAndText_whenParse_thenLexemesAreAddedAndNextParserCalled() throws ProjectException {
        Sentence sentence = new Sentence(new ArrayList<>());
        SentenceParser parser = new SentenceParser();
        TestParser nextParser = new TestParser();
        parser.setNext(nextParser);
        String text = "Hello world!";

        parser.parse(text, sentence);

        assertEquals(2, sentence.getLexemes().size(), "Должно быть создано 2 лексемы");
        assertEquals(2, nextParser.getParseCallCount(), "Следующий парсер должен быть вызван 2 раза");

        List<String> texts = nextParser.getParsedTexts();
        assertEquals("Hello", texts.get(0), "Первая лексема передана с текстом 'Hello'");
        assertEquals("world!", texts.get(1), "Вторая лексема передана с текстом 'world!'");
    }

    @Test
    void givenNonSentenceParent_whenParse_thenThrowsProjectException() {
        SentenceParser parser = new SentenceParser();
        ProjectTextComponent fake = new ProjectTextComponent() {
            @Override public String toOriginalText() { return ""; }
            @Override public int getSymbolCount() { return 0; }
        };

        assertThrows(ProjectException.class, () -> parser.parse("text", fake));
    }

    private static class TestParser extends AbstractParser {
        private int callCount = 0;
        private List<String> parsedTexts = new ArrayList<>();

        @Override
        public void parse(String text, ProjectTextComponent parent) {
            callCount++;
            parsedTexts.add(text);
        }

        public int getParseCallCount() {
            return callCount;
        }

        public List<String> getParsedTexts() {
            return parsedTexts;
        }
    }
}
