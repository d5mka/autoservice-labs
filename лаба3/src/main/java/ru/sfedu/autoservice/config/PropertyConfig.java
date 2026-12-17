package ru.sfedu.autoservice.config;

import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public final class PropertyConfig {
    private PropertyConfig() {
    }

    public static AppConfig load(Path path) {
        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException("Файл настроек не найден: " + path);
        }
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(path)) {
            properties.load(reader);
        } catch (IOException ex) {
            throw new IllegalArgumentException("Не удалось прочитать properties: " + path, ex);
        }
        Map<String, String> values = new HashMap<>();
        properties.forEach((key, value) -> values.put(String.valueOf(key), String.valueOf(value)));
        return new AppConfig(values);
    }
}
