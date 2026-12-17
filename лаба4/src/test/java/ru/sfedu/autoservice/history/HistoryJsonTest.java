package ru.sfedu.autoservice.history;

import org.junit.jupiter.api.Test;
import ru.sfedu.autoservice.model.Client;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HistoryJsonTest extends JsonConverter {
    @Test
    void objectBecomesJsonAndBack() {
        Client client = client();
        String json = objectToJson(client);
        Client back = jsonToObject(json, Client.class);
        assertEquals("Иван", back.getFirstName());
        assertEquals("ivan@mail.ru", back.getEmail());
    }

    @Test
    void mapListBecomesObjects() {
        Map<String, Object> map = objectToMap(client());
        List<Client> clients = jsonArrayToObjectList(List.of(map), Client.class);
        assertEquals(1, clients.size());
        assertEquals("Иванов", clients.get(0).getLastName());
    }

    @Test
    void brokenJsonThrows() {
        assertThrows(IllegalArgumentException.class, () -> jsonToObject("{", Client.class));
    }

    private static Client client() {
        Client client = new Client();
        client.setId(4L);
        client.setFirstName("Иван");
        client.setLastName("Иванов");
        client.setEmail("ivan@mail.ru");
        return client;
    }
}
