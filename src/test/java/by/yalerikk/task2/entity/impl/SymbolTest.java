package by.yalerikk.task2.entity.impl;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SymbolTest {
    @Test
    void givenSymbol_whenToOriginalText_thenReturnsStringOfThatChar() {
        Symbol symbol = new Symbol('a');

        String result = symbol.toOriginalText();

        assertEquals("a", result);
    }

    @Test
    void givenSymbol_whenGetSymbolCount_thenReturnsOne() {
        Symbol symbol = new Symbol('b');

        int count = symbol.getSymbolCount();

        assertEquals(1, count);
    }

    @Test
    void givenSymbol_whenSymbolMethod_thenReturnsChar() {
        Symbol symbol = new Symbol('c');

        char ch = symbol.symbol();

        assertEquals('c', ch);
    }
}
