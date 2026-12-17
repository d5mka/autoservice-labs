package ru.sfedu.autoservice.provider.xml;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Marshaller;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import ru.sfedu.autoservice.api.IDataProvider;
import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.model.Entity;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;

public final class XmlDataProvider<T extends Entity> implements IDataProvider<T> {
    private static final Logger log = LogManager.getLogger(XmlDataProvider.class);
    private final Class<T> type;
    private final Path directory;

    public XmlDataProvider(Class<T> type, Path directory) {
        this.type = type;
        this.directory = directory.resolve(type.getSimpleName());
    }

    @Override
    public void initDataSource() throws MyException {
        try {
            Files.createDirectories(directory);
            log.debug("XML источник готов: {}", directory);
        } catch (IOException ex) {
            throw new MyException("Не удалось подготовить XML: " + directory, ex);
        }
    }

    @Override
    public T saveRecord(T record) throws MyException {
        if (record == null) {
            throw new MyException("Пустая запись XML");
        }
        initDataSource();
        if (record.getId() == null) {
            long next = getAll().stream()
                    .map(Entity::getId)
                    .filter(Objects::nonNull)
                    .mapToLong(Long::longValue)
                    .max()
                    .orElse(0L) + 1L;
            record.setId(next);
        }
        try {
            Marshaller marshaller = JAXBContext.newInstance(type).createMarshaller();
            marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
            marshaller.marshal(record, directory.resolve(record.getId() + ".xml").toFile());
            log.info("XML save {} id={}", type.getSimpleName(), record.getId());
            return record;
        } catch (Exception ex) {
            throw new MyException("Не удалось записать XML " + type.getSimpleName(), ex);
        }
    }

    @Override
    public void deleteRecord(T record) throws MyException {
        if (record == null || record.getId() == null) {
            throw new MyException("Нельзя удалить запись без id");
        }
        Path file = directory.resolve(record.getId() + ".xml");
        try {
            if (!Files.deleteIfExists(file)) {
                throw new MyException("Запись не найдена: " + record.getId());
            }
            log.info("XML delete {} id={}", type.getSimpleName(), record.getId());
        } catch (IOException ex) {
            throw new MyException("Не удалось удалить XML " + file, ex);
        }
    }

    @Override
    public Optional<T> getRecordById(long id) throws MyException {
        Path file = directory.resolve(id + ".xml");
        if (!Files.isRegularFile(file)) {
            return Optional.empty();
        }
        try {
            Object value = JAXBContext.newInstance(type).createUnmarshaller().unmarshal(file.toFile());
            return Optional.of(type.cast(value));
        } catch (Exception ex) {
            throw new MyException("Не удалось прочитать XML " + file, ex);
        }
    }

    @Override
    public List<T> getAll() throws MyException {
        initDataSource();
        List<T> result = new ArrayList<>();
        try (Stream<Path> files = Files.list(directory)) {
            List<Path> xml = files.filter(path -> path.getFileName().toString().endsWith(".xml")).toList();
            for (Path file : xml) {
                String name = file.getFileName().toString();
                long id = Long.parseLong(name.substring(0, name.length() - 4));
                getRecordById(id).ifPresent(result::add);
            }
            return result;
        } catch (IOException ex) {
            throw new MyException("Не удалось прочитать каталог XML " + directory, ex);
        }
    }
}
