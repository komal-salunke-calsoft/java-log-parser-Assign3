package com.company.logparser.model;

import java.util.Objects;

public final class LogEntry {
    private final long lineNumber;
    private final LogLevel level;
    private final String timestamp;
    private final String logger;
    private final String message;
    private final String rawLine;

    public LogEntry(long lineNumber, LogLevel level, String timestamp,
                    String logger, String message, String rawLine) {
        this.lineNumber = lineNumber;
        this.level = Objects.requireNonNull(level);
        this.timestamp = timestamp;
        this.logger = logger;
        this.message = message;
        this.rawLine = rawLine;
    }

    public long getLineNumber() { return lineNumber; }
    public LogLevel getLevel() { return level; }
    public String getTimestamp() { return timestamp; }
    public String getLogger() { return logger; }
    public String getMessage() { return message; }
    public String getRawLine() { return rawLine; }

    @Override
    public String toString() {
        return String.format("%6d | %-7s | %s | %s() : %s",
                lineNumber, level, timestamp, logger, message);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LogEntry other)) return false;
        return lineNumber == other.lineNumber
                && level == other.level
                && Objects.equals(timestamp, other.timestamp)
                && Objects.equals(logger, other.logger)
                && Objects.equals(message, other.message);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lineNumber, level, timestamp, logger, message);
    }
}
