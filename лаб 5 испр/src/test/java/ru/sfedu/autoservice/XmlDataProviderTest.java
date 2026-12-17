package ru.sfedu.autoservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.model.Part;
import ru.sfedu.autoservice.provider.xml.XmlDataProvider;

import java.math.BigDecimal;
import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class XmlDataProviderTest {
    private XmlDataProvider<Part> provider;

    @BeforeEach
    void setUp() throws Exception {
        provider = new XmlDataProvider<>(Part.class, Files.createTempDirectory("xml"));
        provider.initDataSource();
    }

    @Test
    void saveAndReadPart() throws Exception {
        Part saved = provider.saveRecord(part());
        Part loaded = provider.getRecordById(saved.getId()).orElseThrow();
        assertEquals("OIL-1", loaded.getSku());
        assertEquals(0, new BigDecimal("450.50").compareTo(loaded.getSalePrice()));
        assertTrue(loaded.isActive());
    }

    @Test
    void updatePart() throws Exception {
        Part saved = provider.saveRecord(part());
        saved.setName("Масло 5W40");
        provider.saveRecord(saved);
        assertEquals("Масло 5W40", provider.getRecordById(saved.getId()).orElseThrow().getName());
        assertEquals(1, provider.getAll().size());
    }

    @Test
    void deletePart() throws Exception {
        Part saved = provider.saveRecord(part());
        provider.deleteRecord(saved);
        assertTrue(provider.getRecordById(saved.getId()).isEmpty());
    }

    @Test
    void missingDeleteThrows() {
        Part ghost = part();
        ghost.setId(77L);
        assertThrows(MyException.class, () -> provider.deleteRecord(ghost));
    }

    @Test
    void nullSaveThrows() {
        assertThrows(MyException.class, () -> provider.saveRecord(null));
    }

    private static Part part() {
        Part part = new Part();
        part.setSku("OIL-1");
        part.setName("Масло");
        part.setBrand("Shell");
        part.setUnit("л");
        part.setPurchasePrice(new BigDecimal("300.00"));
        part.setSalePrice(new BigDecimal("450.50"));
        part.setActive(true);
        return part;
    }
}
