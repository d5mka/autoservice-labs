package ru.sfedu.autoservice;

import org.junit.jupiter.api.Test;
import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.service.FileService;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FileServiceTest {
    private static final String CSV = "data/Client.csv";
    private static final String XML = "data/Part/1.xml";
    private static final String MISSING_CSV = "data/no-such-Client.csv";
    private static final String MISSING_XML = "data/Part/no-such.xml";

    private final FileService files = new FileService();

    @Test
    void csvPathOpens() throws Exception {
        files.uploadFile(CSV);
    }

    @Test
    void csvMissingPathThrows() {
        MyException error = assertThrows(MyException.class, () -> files.uploadFile(MISSING_CSV));
        assertEquals("something wrong!", error.getMessage());
        assertTrue(error.getCause() instanceof java.io.FileNotFoundException);
    }

    @Test
    void csvValueAndCountMatch() throws Exception {
        assertEquals(2, files.readCsvRecords(CSV).size());
        files.checkCsv(CSV, "Иванов", 2);
    }

    @Test
    void csvWrongCountThrows() {
        MyException error = assertThrows(MyException.class, () -> files.checkCsv(CSV, "Иванов", 1));
        assertTrue(error.getMessage().contains("количество"));
    }

    @Test
    void csvMissingValueThrows() {
        MyException error = assertThrows(MyException.class, () -> files.checkCsv(CSV, "Сидоров", 2));
        assertTrue(error.getMessage().contains("Значение не найдено"));
    }

    @Test
    void xmlPathOpens() throws Exception {
        files.uploadFile(XML);
    }

    @Test
    void xmlMissingPathThrows() {
        MyException error = assertThrows(MyException.class, () -> files.uploadFile(MISSING_XML));
        assertEquals("something wrong!", error.getMessage());
        assertTrue(error.getCause() instanceof java.io.FileNotFoundException);
    }

    @Test
    void xmlValueAndCountMatch() throws Exception {
        assertEquals(1, files.countXmlRecords(XML));
        files.checkXml(XML, "Масло", 1);
    }

    @Test
    void xmlWrongCountThrows() {
        MyException error = assertThrows(MyException.class, () -> files.checkXml(XML, "Масло", 2));
        assertTrue(error.getMessage().contains("количество"));
    }

    @Test
    void xmlMissingValueThrows() {
        MyException error = assertThrows(MyException.class, () -> files.checkXml(XML, "Сидоров", 1));
        assertTrue(error.getMessage().contains("Значение не найдено"));
    }
}
