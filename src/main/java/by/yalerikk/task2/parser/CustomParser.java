package by.yalerikk.task2.parser;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.exception.ProjectException;

public interface CustomParser {
    void setNext(CustomParser next);
    void parse(String text, ProjectTextComponent parent) throws ProjectException;
}
