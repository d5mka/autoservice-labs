package ru.sfedu.autoservice.history;

import java.util.Optional;

public interface HistoryRepository {
    HistoryContent record(Object entity, String methodName, OperationStatus status);

    void save(HistoryContent content);

    Optional<HistoryContent> findById(String id);
}
