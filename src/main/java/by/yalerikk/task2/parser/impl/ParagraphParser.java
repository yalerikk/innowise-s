package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.entity.impl.Paragraph;
import by.yalerikk.task2.entity.impl.Sentence;
import by.yalerikk.task2.exception.ProjectException;
import by.yalerikk.task2.util.RegexPatterns;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;

public class ParagraphParser extends AbstractParser {
    private static final Logger LOGGER = LogManager.getLogger(ParagraphParser.class.getName());

    @Override
    public void parse(String text, ProjectTextComponent parent) throws ProjectException {
        if (parent instanceof Paragraph) {
            Paragraph paragraphParent = (Paragraph) parent;
            String[] sentences = text.split(RegexPatterns.SENTENCE_SPLIT, -1);

            for (String sentStr : sentences) {
                if (sentStr.isBlank()) continue;
                Sentence sentence = new Sentence(new ArrayList<>());
                paragraphParent.getSentences().add(sentence);
                LOGGER.debug("Parsed sentence: {}", sentStr);
                parseNext(sentStr, sentence);
            }
        } else {
            throw new ProjectException("ParagraphParser expects Paragraph parent");
        }
    }
}
