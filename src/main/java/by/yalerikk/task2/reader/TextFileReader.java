package by.yalerikk.task2.reader;

import by.yalerikk.task2.exception.ProjectException;

public interface TextFileReader {
    String read(String filePath) throws ProjectException;
}
