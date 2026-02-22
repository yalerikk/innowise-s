package by.yalerikk.task2.service.impl;

import by.yalerikk.task2.entity.impl.Lexeme;
import by.yalerikk.task2.entity.impl.Paragraph;
import by.yalerikk.task2.entity.impl.Sentence;
import by.yalerikk.task2.entity.impl.Text;
import by.yalerikk.task2.service.TextOperationService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.*;

public class MaxSentencesWithSameWordOperation implements TextOperationService {
    private static final Logger LOGGER = LogManager.getLogger(MaxSentencesWithSameWordOperation.class);

    @Override
    public void execute(Text text) {
        List<Sentence> allSentences = new ArrayList<>();
        for (Paragraph p : text.getParagraphs()) {
            allSentences.addAll(p.getSentences());
        }

        Map<String, Set<Sentence>> wordToSentences = new HashMap<>();

        for (Sentence sentence : allSentences) {
            Set<String> wordsInSentence = new HashSet<>();
            for (Lexeme lexeme : sentence.getLexemes()) {
                String word = lexeme.getWord();
                if (!word.isBlank()) {
                    wordsInSentence.add(word.toLowerCase());
                }
            }
            for (String word : wordsInSentence) {
                wordToSentences.computeIfAbsent(word, k -> new HashSet<>()).add(sentence);
            }
        }

        int max = wordToSentences.values().stream()
                .mapToInt(Set::size)
                .max()
                .orElse(0);
        LOGGER.info("Maximum number of sentences containing the same word: {}", max);
    }
}
