package ru.sfedu.autoservice;

import org.junit.jupiter.api.Test;
import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.service.FileService;

import java.nio.file.Files;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileServiceTest {
    private final FileService files = new FileService();

    @Test
    void existingFileOpens() throws Exception {
        var path = Files.createTempFile("upload", ".txt");
        Files.writeString(path, "акт");
        files.uploadFile(path.toString());
    }

    @Test
    void missingFileThrows() {
        MyException error = assertThrows(MyException.class, () -> files.uploadFile("no-such-file.txt"));
        assertEquals("something wrong!", error.getMessage());
        assertTrue(error.getCause() instanceof java.io.FileNotFoundException);
    }

    @Test
    void recordsHaveExpectedValueAndCount() throws Exception {
        var path = Files.createTempFile("records", ".txt");
        Files.writeString(path, "Иванов\nПетров\n");
        List<String> lines = files.readRecords(path.toString());
        assertEquals(2, lines.size());
        files.checkRecords(path.toString(), "Петров", 2);
    }

    @Test
    void wrongCountThrows() throws Exception {
        var path = Files.createTempFile("records", ".txt");
        Files.writeString(path, "Иванов\n");
        MyException error = assertThrows(MyException.class, () -> files.checkRecords(path.toString(), "Иванов", 3));
        assertTrue(error.getMessage().contains("количество"));
    }

    @Test
    void missingValueThrows() throws Exception {
        var path = Files.createTempFile("records", ".txt");
        Files.writeString(path, "Иванов\n");
        assertThrows(MyException.class, () -> files.checkRecords(path.toString(), "Сидоров", 1));
    }
}
