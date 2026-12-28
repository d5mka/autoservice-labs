package ru.sfedu.autoservice;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.service.FileService;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ModelXmlFileTest {
    private final FileService files = new FileService();

    static Stream<Path> xmlFiles() throws IOException {
        List<Path> result = new ArrayList<>();
        try (Stream<Path> folders = Files.list(Path.of("data"))) {
            for (Path folder : folders.filter(Files::isDirectory).sorted().toList()) {
                try (Stream<Path> listing = Files.list(folder)) {
                    listing.filter(path -> path.getFileName().toString().endsWith(".xml"))
                            .sorted()
                            .forEach(result::add);
                }
            }
        }
        return result.stream();
    }

    @ParameterizedTest(name = "путь открывается {0}")
    @MethodSource("xmlFiles")
    void pathOpens(Path xml) throws Exception {
        files.uploadFile(xml.toString());
    }

    @ParameterizedTest(name = "нет файла {0}")
    @MethodSource("xmlFiles")
    void missingPathThrows(Path xml) {
        String missing = xml + ".missing";
        assertThrows(MyException.class, () -> files.uploadFile(missing));
    }

    @ParameterizedTest(name = "значение и число записей {0}")
    @MethodSource("xmlFiles")
    void valueAndCountMatch(Path xml) throws Exception {
        String path = xml.toString();
        assertEquals(1, files.countXmlRecords(path));
        files.checkXml(path, marker(files.readRecords(path)), 1);
    }

    @ParameterizedTest(name = "неверное число записей {0}")
    @MethodSource("xmlFiles")
    void wrongCountThrows(Path xml) throws Exception {
        String path = xml.toString();
        String value = marker(files.readRecords(path));
        MyException error = assertThrows(MyException.class, () -> files.checkXml(path, value, 2));
        assertTrue(error.getMessage().contains("количество"));
    }

    @ParameterizedTest(name = "нет значения {0}")
    @MethodSource("xmlFiles")
    void missingValueThrows(Path xml) {
        String path = xml.toString();
        MyException error = assertThrows(MyException.class, () -> files.checkXml(path, "НетТакогоЗначения", 1));
        assertTrue(error.getMessage().contains("Значение не найдено"));
    }

    private static String marker(List<String> lines) {
        for (String line : lines) {
            String value = line.replaceAll("<[^>]+>", "").trim();
            if (!value.isEmpty() && !"false".equals(value) && !"0".equals(value) && !"true".equals(value)) {
                return value;
            }
        }
        return "1";
    }
}
