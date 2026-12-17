package ru.sfedu.autoservice.config;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class AppConfig {
    private final Map<String, String> values;

    public AppConfig(Map<String, String> values) {
        this.values = Map.copyOf(values);
    }

    public String get(String key) {
        return values.get(key);
    }

    public List<String> getList(String key) {
        String value = values.get(key);
        if (value == null || value.isBlank()) {
            return List.of();
        }
        return Arrays.stream(value.split(","))
                .map(String::trim)
                .filter(item -> !item.isEmpty())
                .toList();
    }


    public Map<Integer, String> getIntMap(String prefix) {
        String head = prefix.endsWith(".") ? prefix : prefix + ".";
        Map<Integer, String> result = new TreeMap<>();
        values.forEach((key, value) -> {
            if (key.startsWith(head)) {
                result.put(Integer.valueOf(key.substring(head.length())), value);
            }
        });
        return result;
    }
}
