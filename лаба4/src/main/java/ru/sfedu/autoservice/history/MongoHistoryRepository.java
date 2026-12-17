package ru.sfedu.autoservice.history;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import ru.sfedu.autoservice.Constants;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public final class MongoHistoryRepository implements HistoryRepository, AutoCloseable {
    private final MongoClient client;
    private final MongoCollection<Document> collection;
    private final JsonConverter json = new JsonConverter();

    public MongoHistoryRepository() {
        this(Constants.MONGO_URI, Constants.MONGO_DATABASE, Constants.MONGO_COLLECTION);
    }

    public MongoHistoryRepository(String uri, String database, String collectionName) {
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(uri))
                .applyToClusterSettings(builder -> builder.serverSelectionTimeout(800, TimeUnit.MILLISECONDS))
                .build();
        this.client = MongoClients.create(settings);
        this.collection = client.getDatabase(database).getCollection(collectionName);
    }

    @Override
    public HistoryContent record(Object entity, String methodName, OperationStatus status) {
        HistoryContent content = new HistoryContent();
        content.setId(UUID.randomUUID().toString());
        content.setClassName(entity.getClass().getSimpleName());
        content.setCreatedDate(new Date());
        content.setActor(Constants.DEFAULT_ACTOR);
        content.setMethodName(methodName);
        content.setObject(json.objectToMap(entity));
        content.setStatus(status);
        save(content);
        return content;
    }

    @Override
    public void save(HistoryContent content) {
        Document document = new Document("_id", content.getId())
                .append("className", content.getClassName())
                .append("createdDate", content.getCreatedDate())
                .append("actor", content.getActor())
                .append("methodName", content.getMethodName())
                .append("object", new Document(content.getObject()))
                .append("status", content.getStatus() == null ? null : content.getStatus().name());
        collection.insertOne(document);
    }

    @Override
    public Optional<HistoryContent> findById(String id) {
        Document document = collection.find(new Document("_id", id)).first();
        if (document == null) {
            return Optional.empty();
        }
        HistoryContent content = new HistoryContent();
        content.setId(document.getString("_id"));
        content.setClassName(document.getString("className"));
        content.setCreatedDate(document.getDate("createdDate"));
        content.setActor(document.getString("actor"));
        content.setMethodName(document.getString("methodName"));
        Document object = document.get("object", Document.class);
        Map<String, Object> values = new LinkedHashMap<>();
        if (object != null) {
            object.forEach(values::put);
        }
        content.setObject(values);
        String status = document.getString("status");
        if (status != null) {
            content.setStatus(OperationStatus.valueOf(status));
        }
        return Optional.of(content);
    }

    @Override
    public void close() {
        client.close();
    }
}
