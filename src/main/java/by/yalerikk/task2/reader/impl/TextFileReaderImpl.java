package by.yalerikk.task2.reader.impl;

import by.yalerikk.task2.exception.ProjectException;
import by.yalerikk.task2.reader.TextFileReader;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class TextFileReaderImpl implements TextFileReader {
    private static final Logger LOGGER = LogManager.getLogger(TextFileReaderImpl.class.getName());

    @Override
    public String read(String filePath) throws ProjectException {
        LOGGER.info("Reading file: {}", filePath);
        String text;

        // from resources
        InputStream inputStream = getClass().getClassLoader().getResourceAsStream(filePath);
        if (inputStream != null) {
            try {
                text = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
                LOGGER.info("Read text from resource");
                return text;
            } catch (IOException e) {
                throw new ProjectException("Error reading resource: " + filePath, e);
            }
        }

        // from file
        Path path = Paths.get(filePath);
        if (!Files.exists(path)) {
            LOGGER.warn("File not found: {}", filePath);
            throw new ProjectException("File does not exist: " + filePath);
        }

        try {
            text = Files.readString(path, StandardCharsets.UTF_8);
            LOGGER.info("Read text from file");
        } catch (IOException e) {
            throw new ProjectException("Error reading file: " + filePath, e);
        }

        return text;
    }
}
