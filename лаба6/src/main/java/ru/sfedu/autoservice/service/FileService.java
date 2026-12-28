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

    public List<String> readCsvRecords(String fileName) throws MyException {
        List<String> lines = readRecords(fileName);
        if (lines.isEmpty()) {
            return List.of();
        }
        return lines.subList(1, lines.size());
    }

    public int countXmlRecords(String fileName) throws MyException {
        List<String> lines = readRecords(fileName);
        boolean hasRecord = lines.stream().anyMatch(line -> line.contains("<id>"));
        return hasRecord ? 1 : 0;
    }

    public void checkCsv(String fileName, String expectedValue, int expectedCount) throws MyException {
        List<String> records = readCsvRecords(fileName);
        check(fileName, records, expectedValue, expectedCount);
    }

    public void checkXml(String fileName, String expectedValue, int expectedCount) throws MyException {
        List<String> lines = readRecords(fileName);
        int count = countXmlRecords(fileName);
        if (count != expectedCount) {
            throw new MyException("Неверное количество записей: " + count);
        }
        boolean found = lines.stream().anyMatch(line -> line.contains(expectedValue));
        if (!found) {
            throw new MyException("Значение не найдено: " + expectedValue);
        }
        log.info("XML {} проверен, записей {}", fileName, count);
    }

    private void check(String fileName, List<String> records, String expectedValue, int expectedCount) throws MyException {
        if (records.size() != expectedCount) {
            throw new MyException("Неверное количество записей: " + records.size());
        }
        boolean found = records.stream().anyMatch(line -> line.contains(expectedValue));
        if (!found) {
            throw new MyException("Значение не найдено: " + expectedValue);
        }
        log.info("CSV {} проверен, записей {}", fileName, expectedCount);
    }
}
