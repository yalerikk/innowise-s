package by.yalerikk.task2.reader.impl;

import by.yalerikk.task2.exception.ProjectException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TextFileReaderImplTest {
    @TempDir
    Path tempDir;

    @Test
    void givenExistingFile_whenRead_thenReturnsContent() throws IOException, ProjectException {
        Path file = tempDir.resolve("test.txt");
        String expected = "Hello, world!\nSecond line.";
        Files.writeString(file, expected);

        TextFileReaderImpl reader = new TextFileReaderImpl();

        String result = reader.read(file.toString());

        assertEquals(expected, result);
    }

    @Test
    void givenNonExistentFile_whenRead_thenThrowsProjectException() {
        TextFileReaderImpl reader = new TextFileReaderImpl();
        String nonExistent = tempDir.resolve("missing.txt").toString();

        assertThrows(ProjectException.class, () -> reader.read(nonExistent));
    }

    @Test
    void givenFileWithUtf8Content_whenRead_thenReturnsCorrectString() throws IOException, ProjectException {
        Path file = tempDir.resolve("utf8.txt");
        String expected = "Привет, мир!";
        Files.writeString(file, expected, java.nio.charset.StandardCharsets.UTF_8);

        TextFileReaderImpl reader = new TextFileReaderImpl();

        String result = reader.read(file.toString());

        assertEquals(expected, result);
    }
}
