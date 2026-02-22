package by.yalerikk.task2;

import by.yalerikk.task2.entity.impl.Text;
import by.yalerikk.task2.exception.ProjectException;
import by.yalerikk.task2.parser.CustomParser;
import by.yalerikk.task2.parser.ParserChainFactory;
import by.yalerikk.task2.reader.TextFileReader;
import by.yalerikk.task2.reader.impl.TextFileReaderImpl;
import by.yalerikk.task2.service.TextOperationService;
import by.yalerikk.task2.service.impl.MaxSentencesWithSameWordOperation;
import by.yalerikk.task2.service.impl.SortSentencesByLexemeCountOperation;
import by.yalerikk.task2.service.impl.SwapFirstLastLexemeOperation;
import by.yalerikk.task2.util.Constants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);

    public static void main(String[] args) {
        LOGGER.info("Starting Text Application");

        try {
            TextFileReader reader = new TextFileReaderImpl();
            Text text = new Text(new ArrayList<>());
            CustomParser parser = ParserChainFactory.createChain();

            String filePath = args.length > 0 ? args[0] : Constants.DEFAULT_FILE_PATH;
            String content = reader.read(filePath);

            parser.parse(content, text);

            LOGGER.info("Parsing complete. Symbol count: {}", text.getSymbolCount());
            LOGGER.info("Reconstructed text:\n{}", text.toOriginalText());

            List<TextOperationService> operations = List.of(
                    new MaxSentencesWithSameWordOperation(),
                    new SortSentencesByLexemeCountOperation(),
                    new SwapFirstLastLexemeOperation()
            );

            for (TextOperationService op : operations) {
                op.execute(text);
            }

            LOGGER.info("Modified text after operations:\n{}", text.toOriginalText());
        } catch (ProjectException e) {
            LOGGER.error("Error: ", e);
        }
    }
}