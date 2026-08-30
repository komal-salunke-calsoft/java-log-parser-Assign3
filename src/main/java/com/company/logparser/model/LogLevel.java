package com.company.logparser.model;

import java.util.Locale;

public enum LogLevel {
    INFO,
    WARNING,
    ERROR,
    DEBUG;

    public static LogLevel fromString(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Log level cannot be empty");
        }

        return switch (value.trim().toUpperCase(Locale.ROOT)) {
            case "INFO" -> INFO;
            case "WARNING", "WARN" -> WARNING;
            case "ERROR" -> ERROR;
            case "DEBUG" -> DEBUG;
            default -> throw new IllegalArgumentException("Unsupported log level: " + value);
        };
    }
}
