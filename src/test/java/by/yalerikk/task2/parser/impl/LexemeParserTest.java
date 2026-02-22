package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.impl.Lexeme;
import by.yalerikk.task2.exception.ProjectException;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

class LexemeParserTest {
    @Test
    void givenLexemeParentAndText_whenParse_thenSymbolsAreAdded() throws ProjectException {
        Lexeme lexeme = new Lexeme(new ArrayList<>());
        LexemeParser parser = new LexemeParser();
        String text = "Hello";

        parser.parse(text, lexeme);
        
        assertEquals(5, lexeme.getSymbols().size());
        assertEquals('H', lexeme.getSymbols().get(0).symbol());
        assertEquals('e', lexeme.getSymbols().get(1).symbol());
        assertEquals('l', lexeme.getSymbols().get(2).symbol());
        assertEquals('l', lexeme.getSymbols().get(3).symbol());
        assertEquals('o', lexeme.getSymbols().get(4).symbol());
    }

    @Test
    void givenNonLexemeParent_whenParse_thenThrowsProjectException() {
        Object wrongParent = new Object(); 
        LexemeParser parser = new LexemeParser();
        String text = "Hello";

        by.yalerikk.task2.entity.ProjectTextComponent fake = new by.yalerikk.task2.entity.ProjectTextComponent() {
            @Override public String toOriginalText() { return ""; }
            @Override public int getSymbolCount() { return 0; }
        };
        assertThrows(ProjectException.class, () -> parser.parse(text, fake));
    }
}
