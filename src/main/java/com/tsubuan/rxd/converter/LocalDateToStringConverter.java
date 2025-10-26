package com.tsubuan.rxd.converter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class LocalDateToStringConverter implements AttributeConverter<LocalDate, String> {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    @Override
    public String convertToDatabaseColumn(LocalDate date) {
        return date != null ? date.format(FORMATTER) : null;
    }

    @Override
    public LocalDate convertToEntityAttribute(String dateString) {
        return dateString != null && !dateString.isEmpty() ? LocalDate.parse(dateString, FORMATTER) : null;
    }

}
