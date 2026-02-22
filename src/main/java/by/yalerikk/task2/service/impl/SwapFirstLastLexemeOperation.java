package by.yalerikk.task2.service.impl;

import by.yalerikk.task2.entity.impl.Lexeme;
import by.yalerikk.task2.entity.impl.Paragraph;
import by.yalerikk.task2.entity.impl.Sentence;
import by.yalerikk.task2.entity.impl.Text;
import by.yalerikk.task2.service.TextOperationService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Collections;
import java.util.List;

public class SwapFirstLastLexemeOperation implements TextOperationService {
    private static final Logger LOGGER = LogManager.getLogger(SwapFirstLastLexemeOperation.class);

    @Override
    public void execute(Text text) {
        for (Paragraph p : text.getParagraphs()) {
            for (Sentence s : p.getSentences()) {
                List<Lexeme> lexemes = s.getLexemes();

                if (lexemes.size() >= 2) {
                    Collections.swap(lexemes, 0, lexemes.size() - 1);
                }
            }
        }
        LOGGER.info("Swapped first and last lexeme in each sentence.");
    }
}
