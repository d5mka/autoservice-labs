package ru.sfedu.autoservice;

import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class LoggingTest {
    @Test
    void clientWritesSystemInfoToLogFile() throws Exception {
        AutoserviceClient.main(new String[0]);
        String log = Files.readString(Path.of("logs/autoservice.log"));
        assertTrue(log.contains("Operating System"));
        assertTrue(log.contains("JRE:"));
        assertTrue(log.contains("Test INFO logging."));
        assertTrue(log.contains("starting application"));
    }
}
