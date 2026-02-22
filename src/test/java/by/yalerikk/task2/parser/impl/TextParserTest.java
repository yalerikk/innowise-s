package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.entity.impl.Text;
import by.yalerikk.task2.exception.ProjectException;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TextParserTest {
    @Test
    void givenTextParentAndContent_whenParse_thenParagraphsAreAddedAndNextParserCalled() throws ProjectException {
        Text text = new Text(new ArrayList<>());
        TextParser parser = new TextParser();
        TestParser nextParser = new TestParser();
        parser.setNext(nextParser);
        String content = "First paragraph.\n\nSecond paragraph.";

        parser.parse(content, text);

        assertEquals(2, text.getParagraphs().size());
        assertEquals(2, nextParser.getParseCallCount());
        List<String> texts = nextParser.getParsedTexts();
        assertEquals("First paragraph.", texts.get(0));
        assertEquals("Second paragraph.", texts.get(1));
    }

    @Test
    void givenNonTextParent_whenParse_thenThrowsProjectException() {
        TextParser parser = new TextParser();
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
