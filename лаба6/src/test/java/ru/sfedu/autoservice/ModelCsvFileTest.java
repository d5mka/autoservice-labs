package ru.sfedu.autoservice;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.service.FileService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelCsvFileTest {
    private final FileService files = new FileService();

    static Stream<Path> csvFiles() throws IOException {
        try (Stream<Path> listing = Files.list(Path.of("data"))) {
            return listing.filter(path -> path.getFileName().toString().endsWith(".csv")).sorted().toList().stream();
        }
    }

    @ParameterizedTest(name = "путь открывается {0}")
    @MethodSource("csvFiles")
    void pathOpens(Path csv) throws Exception {
        files.uploadFile(csv.toString());
    }

    @ParameterizedTest(name = "нет файла {0}")
    @MethodSource("csvFiles")
    void missingPathThrows(Path csv) {
        String missing = csv + ".missing";
        assertThrows(MyException.class, () -> files.uploadFile(missing));
    }

    @ParameterizedTest(name = "значение и число записей {0}")
    @MethodSource("csvFiles")
    void valueAndCountMatch(Path csv) throws Exception {
        String path = csv.toString();
        List<String> records = files.readCsvRecords(path);
        assertTrue(records.size() >= 1, csv.getFileName().toString());
        files.checkCsv(path, marker(records.get(0)), records.size());
    }

    @ParameterizedTest(name = "неверное число записей {0}")
    @MethodSource("csvFiles")
    void wrongCountThrows(Path csv) throws Exception {
        String path = csv.toString();
        List<String> records = files.readCsvRecords(path);
        String value = marker(records.get(0));
        MyException error = assertThrows(MyException.class, () -> files.checkCsv(path, value, records.size() + 1));
        assertTrue(error.getMessage().contains("количество"));
    }

    @ParameterizedTest(name = "нет значения {0}")
    @MethodSource("csvFiles")
    void missingValueThrows(Path csv) throws Exception {
        String path = csv.toString();
        int count = files.readCsvRecords(path).size();
        MyException error = assertThrows(MyException.class, () -> files.checkCsv(path, "НетТакогоЗначения", count));
        assertTrue(error.getMessage().contains("Значение не найдено"));
    }

    private static String marker(String dataLine) {
        for (String part : dataLine.split(",")) {
            String value = part.replace("\"", "").trim();
            if (!value.isEmpty() && !"false".equals(value) && !"0".equals(value)) {
                return value;
            }
        }
        return dataLine;
    }
}
