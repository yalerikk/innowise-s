package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.exception.ProjectException;
import by.yalerikk.task2.parser.CustomParser;

public abstract class AbstractParser implements CustomParser {
    private CustomParser next;

    @Override
    public void setNext(CustomParser next) {
        this.next = next;
    }

    @Override
    public abstract void parse(String text, ProjectTextComponent parent) throws ProjectException;

    protected void parseNext(String text, ProjectTextComponent parent) throws ProjectException {
        if (next != null) {
            next.parse(text, parent);
        }
    }
}
