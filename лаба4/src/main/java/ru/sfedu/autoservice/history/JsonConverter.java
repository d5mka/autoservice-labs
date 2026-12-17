package ru.sfedu.autoservice.history;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JsonConverter {
    private static final Logger log = LogManager.getLogger(JsonConverter.class);
    private final ObjectMapper mapper = new ObjectMapper();

    public String objectToJson(Object value) {
        try {
            return mapper.writeValueAsString(value);
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new IllegalArgumentException("Не удалось записать JSON", ex);
        }
    }

    public <T> T jsonToObject(String json, Class<T> type) {
        try {
            return mapper.readValue(json, type);
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new IllegalArgumentException("Не удалось прочитать JSON", ex);
        }
    }

    public Map<String, Object> objectToMap(Object value) {
        try {
            return mapper.convertValue(value, new TypeReference<>() { });
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new IllegalArgumentException("Не удалось преобразовать объект в карту", ex);
        }
    }

    protected <T> List<T> jsonArrayToObjectList(List<Map<String, Object>> map, Class<T> tClass) {
        try {
            CollectionType listType = mapper.getTypeFactory().constructCollectionType(ArrayList.class, tClass);
            return mapper.convertValue(map, listType);
        } catch (Exception ex) {
            log.error(ex.getMessage());
            throw new ClassCastException(ex.getMessage());
        }
    }
}
