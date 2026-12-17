package ru.sfedu.autoservice.provider.csv;

import com.opencsv.bean.AbstractBeanField;
import com.opencsv.exceptions.CsvDataTypeMismatchException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class TemporalConverter extends AbstractBeanField<Object, String> {
    @Override
    protected Object convert(String value) throws CsvDataTypeMismatchException {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            Class<?> type = field.getType();
            if (type == LocalDate.class) {
                return LocalDate.parse(value.trim());
            }
            if (type == LocalTime.class) {
                return LocalTime.parse(value.trim());
            }
            return LocalDateTime.parse(value.trim());
        } catch (RuntimeException ex) {
            throw new CsvDataTypeMismatchException(ex.getMessage());
        }
    }

    @Override
    protected String convertToWrite(Object value) {
        return value == null ? "" : value.toString();
    }
}
