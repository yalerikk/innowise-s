package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.entity.impl.Lexeme;
import by.yalerikk.task2.entity.impl.Symbol;
import by.yalerikk.task2.exception.ProjectException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LexemeParser extends AbstractParser {
    private static final Logger LOGGER = LogManager.getLogger(LexemeParser.class.getName());

    @Override
    public void parse(String text, ProjectTextComponent parent) throws ProjectException {
        if (parent instanceof Lexeme) {
            Lexeme lexemeParent = (Lexeme) parent;
            for (char c : text.toCharArray()) {
                lexemeParent.getSymbols().add(new Symbol(c));
            }
            LOGGER.debug("Parsed lexeme into {} symbols", lexemeParent.getSymbols().size());
        } else {
            throw new ProjectException("LexemeParser expects Lexeme parent");
        }
    }
}
