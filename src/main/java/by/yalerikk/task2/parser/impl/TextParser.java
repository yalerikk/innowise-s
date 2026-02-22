package by.yalerikk.task2.parser.impl;

import by.yalerikk.task2.entity.ProjectTextComponent;
import by.yalerikk.task2.entity.impl.Paragraph;
import by.yalerikk.task2.exception.ProjectException;
import by.yalerikk.task2.entity.impl.Text;
import by.yalerikk.task2.util.RegexPatterns;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;

public class TextParser extends AbstractParser {
    private static final Logger LOGGER = LogManager.getLogger(TextParser.class.getName());

    @Override
    public void parse(String text, ProjectTextComponent parent) throws ProjectException {
        if (parent instanceof Text) {
            Text textParent = (Text) parent;
            String[] paragraphs = text.split(RegexPatterns.PARAGRAPH_SPLIT, -1);

            for (String paraStr : paragraphs) {
                if (paraStr.isBlank()) continue;
                Paragraph paragraph = new Paragraph(new ArrayList<>());
                textParent.getParagraphs().add(paragraph);
                LOGGER.debug("Parsed paragraph: {}", paraStr);
                parseNext(paraStr, paragraph);
            }
        } else {
            throw new ProjectException("TextParser expects Text parent");
        }
    }
}
