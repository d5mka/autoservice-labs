package ru.sfedu.autoservice.history;

import org.junit.jupiter.api.Test;
import ru.sfedu.autoservice.Constants;
import ru.sfedu.autoservice.model.Client;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

class MongoHistoryTest extends JsonConverter {
    @Test
    void clientIsStoredInMongoHistory() {
        MongoHistoryRepository repository;
        try {
            repository = new MongoHistoryRepository();
        } catch (RuntimeException ex) {
            assumeTrue(false, "MongoDB недоступна: " + ex.getMessage());
            return;
        }
        try (repository) {
            Client client = new Client();
            client.setId(7L);
            client.setFirstName("Пётр");
            client.setLastName("Петров");
            client.setEmail("petr@mail.ru");
            HistoryContent saved;
            try {
                saved = repository.record(client, "createClient", OperationStatus.SUCCESS);
            } catch (RuntimeException ex) {
                assumeTrue(false, "MongoDB недоступна: " + ex.getMessage());
                return;
            }
            HistoryContent loaded = repository.findById(saved.getId()).orElseThrow();
            assertEquals("Client", loaded.getClassName());
            assertEquals(Constants.DEFAULT_ACTOR, loaded.getActor());
            assertEquals("createClient", loaded.getMethodName());
            assertEquals(OperationStatus.SUCCESS, loaded.getStatus());
            List<Client> restored = jsonArrayToObjectList(List.of(loaded.getObject()), Client.class);
            assertEquals("Пётр", restored.get(0).getFirstName());
        }
    }
}
