package by.yalerikk.task2.entity.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;

import java.util.List;

public class Lexeme implements ProjectTextComponent {
    private List<Symbol> symbols;

    public Lexeme(List<Symbol> symbols) {
        this.symbols = symbols;
    }

    public List<Symbol> getSymbols() {
        return symbols;
    }

    public void setSymbols(List<Symbol> symbols) {
        this.symbols = symbols;
    }

    @Override
    public String toOriginalText() {
        StringBuilder sb = new StringBuilder();
        for (Symbol s : symbols) {
            sb.append(s.toOriginalText());
        }
        return sb.toString();
    }

    @Override
    public int getSymbolCount() {
        return symbols.size();
    }

    public String getWord() {
        StringBuilder sb = new StringBuilder();

        for (Symbol s : symbols) {
            char c = s.symbol();
            if (Character.isLetter(c)) {
                sb.append(Character.toLowerCase(c));
            }
        }

        return sb.toString();
    }
}
