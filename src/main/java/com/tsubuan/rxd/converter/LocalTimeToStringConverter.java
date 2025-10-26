package com.tsubuan.rxd.converter;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter
public class LocalTimeToStringConverter implements AttributeConverter<LocalTime, String> {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    @Override
    public LocalTime convertToEntityAttribute(String timeString) {
        if (timeString != null && !timeString.isEmpty()) {
            return LocalTime.parse(timeString, FORMATTER);
        }
        return null;
    }

    @Override
    public String convertToDatabaseColumn(LocalTime time) {
        return time != null ? time.format(FORMATTER) : null;
    }
}
