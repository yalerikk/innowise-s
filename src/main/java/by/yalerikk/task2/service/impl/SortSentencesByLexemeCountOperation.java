package by.yalerikk.task2.service.impl;

import by.yalerikk.task2.entity.impl.Paragraph;
import by.yalerikk.task2.entity.impl.Sentence;
import by.yalerikk.task2.entity.impl.Text;
import by.yalerikk.task2.service.TextOperationService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortSentencesByLexemeCountOperation implements TextOperationService {
    private static final Logger LOGGER = LogManager.getLogger(SortSentencesByLexemeCountOperation.class.getName());

    @Override
    public void execute(Text text) {
        List<Sentence> allSentences = new ArrayList<>();
        for (Paragraph p : text.getParagraphs()) {
            allSentences.addAll(p.getSentences());
        }

        allSentences.sort(Comparator.comparingInt(s -> s.getLexemes().size()));

        LOGGER.info("Sentences in order of increasing lexeme count:");
        for (int i = 0; i < allSentences.size(); i++) {
            Sentence s = allSentences.get(i);
            LOGGER.info("{}: {} (lexemes: {})", i + 1, s.toOriginalText(), s.getLexemes().size());
        }
    }
}
