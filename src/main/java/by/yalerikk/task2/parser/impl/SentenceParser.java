package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.entity.impl.Lexeme;
import by.yalerikk.task2.entity.impl.Sentence;
import by.yalerikk.task2.exception.ProjectException;
import by.yalerikk.task2.util.RegexPatterns;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;

public class SentenceParser extends AbstractParser {
    private static final Logger LOGGER = LogManager.getLogger(SentenceParser.class.getName());

    @Override
    public void parse(String text, ProjectTextComponent parent) throws ProjectException {
        if (parent instanceof Sentence) {
            Sentence sentenceParent = (Sentence) parent;
            String[] lexemes = text.split(RegexPatterns.LEXEME_SPLIT, -1);

            for (String lexStr : lexemes) {
                if (lexStr.isBlank()) continue;
                Lexeme lexeme = new Lexeme(new ArrayList<>());
                sentenceParent.getLexemes().add(lexeme);
                LOGGER.debug("Parsed lexeme: {}", lexStr);
                parseNext(lexStr, lexeme);
            }
        } else {
            throw new ProjectException("SentenceParser expects Sentence parent");
        }
    }
}
