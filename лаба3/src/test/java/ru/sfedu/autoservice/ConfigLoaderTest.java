package ru.sfedu.autoservice;

import org.junit.jupiter.api.Test;
import ru.sfedu.autoservice.config.AppConfig;
import ru.sfedu.autoservice.config.ConfigLoader;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ConfigLoaderTest {
    @Test
    void propertiesGivePlanetsAndMonths() {
        assertPlanetsAndMonths(ConfigLoader.load(Path.of("environment.properties")));
    }

    @Test
    void yamlGivesPlanetsAndMonths() {
        assertPlanetsAndMonths(ConfigLoader.load(Path.of("environment.yml")));
    }

    @Test
    void xmlGivesPlanetsAndMonths() {
        assertPlanetsAndMonths(ConfigLoader.load(Path.of("environment.xml")));
    }

    @Test
    void defaultPathReadsProperties() {
        String previous = System.getProperty(Constants.CONFIG_PATH);
        System.clearProperty(Constants.CONFIG_PATH);
        try {
            assertPlanetsAndMonths(ConfigLoader.load());
        } finally {
            if (previous != null) {
                System.setProperty(Constants.CONFIG_PATH, previous);
            }
        }
    }

    @Test
    void missingFileThrows() {
        assertThrows(IllegalArgumentException.class, () -> ConfigLoader.load(Path.of("no-such.properties")));
    }

    private static void assertPlanetsAndMonths(AppConfig config) {
        List<String> planets = config.getList(Constants.PLANETS);
        assertEquals(List.of("Земля", "Сатурн", "Марс", "Венера"), planets);
        Map<Integer, String> months = config.getIntMap(Constants.MONTHS);
        assertEquals(12, months.size());
        assertEquals("Январь", months.get(1));
        assertEquals("Декабрь", months.get(12));
    }
}
