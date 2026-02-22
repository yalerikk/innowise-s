package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.exception.ProjectException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AbstractParserTest {

    @Test
    void givenParserChain_whenParseNextCalled_thenNextParserReceivesCall() throws ProjectException {
        TestParser first = new TestParser();
        TestParser second = new TestParser();
        first.setNext(second);
        ProjectTextComponent dummy = new ProjectTextComponent() {
            @Override public String toOriginalText() { return ""; }
            @Override public int getSymbolCount() { return 0; }
        };

        first.parse("text", dummy);

        assertTrue(first.wasParseCalled());
        assertTrue(second.wasParseCalled());
    }

    @Test
    void givenNoNextParser_whenParseNextCalled_thenNoException() throws ProjectException {
        TestParser first = new TestParser();
        ProjectTextComponent dummy = new ProjectTextComponent() {
            @Override public String toOriginalText() { return ""; }
            @Override public int getSymbolCount() { return 0; }
        };

        assertDoesNotThrow(() -> first.parse("text", dummy));
        assertTrue(first.wasParseCalled());
    }

    private static class TestParser extends AbstractParser {
        private boolean parseCalled = false;

        @Override
        public void parse(String text, ProjectTextComponent parent) throws ProjectException {
            parseCalled = true;
            parseNext(text, parent);
        }

        public boolean wasParseCalled() { return parseCalled; }
    }
}
