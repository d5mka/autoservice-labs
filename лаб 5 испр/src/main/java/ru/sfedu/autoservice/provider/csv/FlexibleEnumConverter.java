package ru.sfedu.autoservice.provider.csv;

import com.opencsv.bean.AbstractBeanField;
import com.opencsv.exceptions.CsvDataTypeMismatchException;

public class FlexibleEnumConverter extends AbstractBeanField<Object, String> {
    @Override
    protected Object convert(String value) throws CsvDataTypeMismatchException {
        if (value == null || value.isBlank()) {
            return null;
        }
        try {
            @SuppressWarnings({"unchecked", "rawtypes"})
            Class<? extends Enum> type = (Class<? extends Enum>) field.getType();
            return Enum.valueOf(type, value.trim());
        } catch (RuntimeException ex) {
            throw new CsvDataTypeMismatchException(ex.getMessage());
        }
    }

    @Override
    protected String convertToWrite(Object value) {
        return value == null ? "" : ((Enum<?>) value).name();
    }
}
