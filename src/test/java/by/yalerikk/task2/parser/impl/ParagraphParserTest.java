package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.entity.impl.Paragraph;
import by.yalerikk.task2.exception.ProjectException;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ParagraphParserTest {
    @Test
    void givenParagraphParentAndText_whenParse_thenSentencesAreAddedAndNextParserCalled() throws ProjectException {
        Paragraph paragraph = new Paragraph(new ArrayList<>());
        ParagraphParser parser = new ParagraphParser();
        TestParser nextParser = new TestParser();
        parser.setNext(nextParser);
        String text = "First sentence. Second sentence?";

        parser.parse(text, paragraph);

        assertEquals(2, paragraph.getSentences().size());
        assertEquals(2, nextParser.getParseCallCount());
        List<String> texts = nextParser.getParsedTexts();
        assertEquals("First sentence.", texts.get(0));
        assertEquals("Second sentence?", texts.get(1));
    }

    @Test
    void givenTextWithTrailingPunctuation_whenParse_thenSentencesSplitCorrectly() throws ProjectException {
        Paragraph paragraph = new Paragraph(new ArrayList<>());
        ParagraphParser parser = new ParagraphParser();
        TestParser nextParser = new TestParser();
        parser.setNext(nextParser);
        String text = "Hello! How are you? Fine.";

        parser.parse(text, paragraph);

        assertEquals(3, paragraph.getSentences().size());
        assertEquals(3, nextParser.getParseCallCount());
        List<String> texts = nextParser.getParsedTexts();
        assertEquals("Hello!", texts.get(0));
        assertEquals("How are you?", texts.get(1));
        assertEquals("Fine.", texts.get(2));
    }

    @Test
    void givenNonParagraphParent_whenParse_thenThrowsProjectException() {
        ParagraphParser parser = new ParagraphParser();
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

        public int getParseCallCount() { return callCount; }
        public List<String> getParsedTexts() { return parsedTexts; }
    }
}
