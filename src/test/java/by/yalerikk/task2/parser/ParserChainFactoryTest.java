package by.yalerikk.task2.parser;

import by.yalerikk.task2.entity.impl.Text;
import by.yalerikk.task2.exception.ProjectException;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class ParserChainFactoryTest {
    @Test
    void givenFactory_whenCreateChain_thenReturnsNonNullParser() {
        CustomParser parser = ParserChainFactory.createChain();

        assertNotNull(parser);
    }

    @Test
    void givenChain_whenParsingSimpleText_thenNoException() throws ProjectException {
        CustomParser parser = ParserChainFactory.createChain();
        Text text = new Text(new ArrayList<>());
        String content = "Hello world.";

        assertDoesNotThrow(() -> parser.parse(content, text));
        assertEquals(1, text.getParagraphs().size());
        assertEquals(1, text.getParagraphs().get(0).getSentences().size());
        assertEquals(2, text.getParagraphs().get(0).getSentences().get(0).getLexemes().size());
    }
}
