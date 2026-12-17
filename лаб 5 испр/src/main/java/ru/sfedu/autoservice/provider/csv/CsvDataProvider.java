package ru.sfedu.autoservice.provider.csv;

import com.opencsv.bean.CsvToBeanBuilder;
import com.opencsv.bean.HeaderColumnNameMappingStrategy;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.sfedu.autoservice.api.IDataProvider;
import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.model.Entity;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class CsvDataProvider<T extends Entity> implements IDataProvider<T> {
    private static final Logger log = LogManager.getLogger(CsvDataProvider.class);
    private final Class<T> type;
    private final Path file;

    public CsvDataProvider(Class<T> type, Path directory) {
        this.type = type;
        this.file = directory.resolve(type.getSimpleName() + ".csv");
    }

    @Override
    public void initDataSource() throws MyException {
        try {
            Files.createDirectories(file.getParent());
            if (Files.notExists(file)) {
                Files.createFile(file);
            }
            log.debug("CSV источник готов: {}", file);
        } catch (IOException ex) {
            throw new MyException("Не удалось подготовить CSV: " + file, ex);
        }
    }

    @Override
    public T saveRecord(T record) throws MyException {
        if (record == null) {
            throw new MyException("Пустая запись CSV");
        }
        List<T> all = new ArrayList<>(getAll());
        if (record.getId() == null) {
            long next = all.stream()
                    .map(Entity::getId)
                    .filter(Objects::nonNull)
                    .mapToLong(Long::longValue)
                    .max()
                    .orElse(0L) + 1L;
            record.setId(next);
            all.add(record);
            log.info("CSV insert {} id={}", type.getSimpleName(), next);
        } else {
            boolean updated = false;
            for (int i = 0; i < all.size(); i++) {
                if (record.getId().equals(all.get(i).getId())) {
                    all.set(i, record);
                    updated = true;
                    break;
                }
            }
            if (!updated) {
                all.add(record);
            }
            log.info("CSV save {} id={}", type.getSimpleName(), record.getId());
        }
        write(all);
        return record;
    }

    @Override
    public void deleteRecord(T record) throws MyException {
        if (record == null || record.getId() == null) {
            throw new MyException("Нельзя удалить запись без id");
        }
        List<T> all = new ArrayList<>(getAll());
        boolean removed = all.removeIf(item -> record.getId().equals(item.getId()));
        if (!removed) {
            throw new MyException("Запись не найдена: " + record.getId());
        }
        write(all);
        log.info("CSV delete {} id={}", type.getSimpleName(), record.getId());
    }

    @Override
    public Optional<T> getRecordById(long id) throws MyException {
        return getAll().stream().filter(item -> item.getId() != null && item.getId() == id).findFirst();
    }

    @Override
    public List<T> getAll() throws MyException {
        initDataSource();
        try {
            if (Files.size(file) == 0) {
                return List.of();
            }
        } catch (IOException ex) {
            throw new MyException("Не удалось проверить CSV " + file, ex);
        }
        try (Reader reader = Files.newBufferedReader(file)) {
            HeaderColumnNameMappingStrategy<T> strategy = new HeaderColumnNameMappingStrategy<>();
            strategy.setType(type);
            List<T> rows = new CsvToBeanBuilder<T>(reader)
                    .withType(type)
                    .withMappingStrategy(strategy)
                    .build()
                    .parse();
            log.debug("CSV read {} rows={}", type.getSimpleName(), rows.size());
            return rows;
        } catch (IOException | RuntimeException ex) {
            throw new MyException("Не удалось прочитать CSV " + file, ex);
        }
    }

    private void write(List<T> rows) throws MyException {
        initDataSource();
        try (Writer writer = Files.newBufferedWriter(file)) {
            HeaderColumnNameMappingStrategy<T> strategy = new HeaderColumnNameMappingStrategy<>();
            strategy.setType(type);
            new StatefulBeanToCsvBuilder<T>(writer)
                    .withMappingStrategy(strategy)
                    .build()
                    .write(rows.stream().sorted(Comparator.comparing(Entity::getId)).toList());
        } catch (IOException | CsvDataTypeMismatchException | CsvRequiredFieldEmptyException ex) {
            throw new MyException("Не удалось записать CSV " + file, ex);
        }
    }
}
