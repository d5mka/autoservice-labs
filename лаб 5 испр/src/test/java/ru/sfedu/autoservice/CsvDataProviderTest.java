package ru.sfedu.autoservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.model.Client;
import ru.sfedu.autoservice.model.UserStatus;
import ru.sfedu.autoservice.provider.csv.CsvDataProvider;

import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CsvDataProviderTest {
    private CsvDataProvider<Client> provider;

    @BeforeEach
    void setUp() throws Exception {
        provider = new CsvDataProvider<>(Client.class, Files.createTempDirectory("csv"));
        provider.initDataSource();
    }

    @Test
    void saveAndReadClient() throws Exception {
        Client saved = provider.saveRecord(client());
        Client loaded = provider.getRecordById(saved.getId()).orElseThrow();
        assertEquals("ivan@mail.ru", loaded.getEmail());
        assertEquals("Иванов", loaded.getLastName());
        assertEquals(UserStatus.ACTIVE, loaded.getStatus());
        assertEquals(3, loaded.getLoyaltyPoints());
    }

    @Test
    void updateKeepsOneRecord() throws Exception {
        Client saved = provider.saveRecord(client());
        saved.setPhone("900");
        provider.saveRecord(saved);
        assertEquals("900", provider.getRecordById(saved.getId()).orElseThrow().getPhone());
        assertEquals(1, provider.getAll().size());
    }

    @Test
    void deleteRemovesRecord() throws Exception {
        Client saved = provider.saveRecord(client());
        provider.deleteRecord(saved);
        assertTrue(provider.getRecordById(saved.getId()).isEmpty());
    }

    @Test
    void missingDeleteThrows() {
        Client ghost = client();
        ghost.setId(99L);
        assertThrows(MyException.class, () -> provider.deleteRecord(ghost));
    }

    @Test
    void nullSaveThrows() {
        assertThrows(MyException.class, () -> provider.saveRecord(null));
    }

    private static Client client() {
        Client client = new Client();
        client.setEmail("ivan@mail.ru");
        client.setFirstName("Иван");
        client.setLastName("Иванов");
        client.setStatus(UserStatus.ACTIVE);
        client.setLoyaltyPoints(3);
        return client;
    }
}
