package by.yalerikk.task2.entity.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;

public record Symbol(char symbol) implements ProjectTextComponent {
    @Override
    public String toOriginalText() {
        return String.valueOf(symbol);
    }

    @Override
    public int getSymbolCount() {
        return 1;
    }
}
