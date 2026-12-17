package ru.sfedu.autoservice.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.sfedu.autoservice.exception.MyException;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileService {
    private static final Logger log = LogManager.getLogger(FileService.class);

    public void uploadFile(String fileName) throws MyException {
        try (FileInputStream stream = new FileInputStream(fileName)) {
            log.info("Файл открыт: {}", fileName);
            log.debug("Доступно байт: {}", stream.available());
        } catch (FileNotFoundException ex) {
            log.error("Файл не найден: {}", fileName);
            throw new MyException("something wrong!", ex);
        } catch (IOException ex) {
            log.error(ex.getMessage());
            throw new MyException("Не удалось прочитать файл", ex);
        }
    }

    public List<String> readRecords(String fileName) throws MyException {
        try {
            List<String> lines = Files.readAllLines(Path.of(fileName));
            log.debug("В файле {} записей: {}", fileName, lines.size());
            return lines;
        } catch (IOException ex) {
            log.error("Файл не прочитан: {}", fileName);
            throw new MyException("something wrong!", ex);
        }
    }

    public void checkRecords(String fileName, String expectedValue, int expectedCount) throws MyException {
        List<String> lines = readRecords(fileName);
        if (lines.size() != expectedCount) {
            throw new MyException("Неверное количество записей: " + lines.size());
        }
        boolean found = lines.stream().anyMatch(line -> line.contains(expectedValue));
        if (!found) {
            throw new MyException("Значение не найдено: " + expectedValue);
        }
        log.info("Файл {} проверен, записей {}", fileName, expectedCount);
    }
}
