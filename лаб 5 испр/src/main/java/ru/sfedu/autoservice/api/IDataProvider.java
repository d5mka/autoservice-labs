package ru.sfedu.autoservice.api;

import ru.sfedu.autoservice.exception.MyException;
import ru.sfedu.autoservice.model.Entity;

import java.util.List;
import java.util.Optional;

public interface IDataProvider<T extends Entity> {
    void initDataSource() throws MyException;
    T saveRecord(T record) throws MyException;
    void deleteRecord(T record) throws MyException;
    Optional<T> getRecordById(long id) throws MyException;
    List<T> getAll() throws MyException;
}
