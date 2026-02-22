package by.yalerikk.task2.parser;

import by.yalerikk.task2.parser.impl.LexemeParser;
import by.yalerikk.task2.parser.impl.ParagraphParser;
import by.yalerikk.task2.parser.impl.SentenceParser;
import by.yalerikk.task2.parser.impl.TextParser;

public class ParserChainFactory {
    public static CustomParser createChain() {
        CustomParser textParser = new TextParser();
        CustomParser paragraphParser = new ParagraphParser();
        CustomParser sentenceParser = new SentenceParser();
        CustomParser lexemeParser = new LexemeParser();

        textParser.setNext(paragraphParser);
        paragraphParser.setNext(sentenceParser);
        sentenceParser.setNext(lexemeParser);

        return textParser;
    }
}
