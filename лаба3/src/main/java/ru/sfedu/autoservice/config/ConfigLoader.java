package ru.sfedu.autoservice.config;

import ru.sfedu.autoservice.Constants;

import java.nio.file.Path;

public final class ConfigLoader {
    private ConfigLoader() {
    }

    public static AppConfig load() {
        String configured = System.getProperty(Constants.CONFIG_PATH, Constants.DEFAULT_CONFIG);
        return load(Path.of(configured));
    }

    public static AppConfig load(Path path) {
        String name = path.getFileName().toString().toLowerCase();
        if (name.endsWith(".yml") || name.endsWith(".yaml")) {
            return YamlConfig.load(path);
        }
        if (name.endsWith(".xml")) {
            return XmlConfig.load(path);
        }
        return PropertyConfig.load(path);
    }
}
