package com.company.logparser.service;

import com.company.logparser.model.LogEntry;
import com.company.logparser.model.LogLevel;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class LogQueryServiceTest {

    private final LogQueryService service = new LogQueryService();

    private LogEntry entry(long line, LogLevel level, String message) {
        return new LogEntry(
                line, level, "2019-10-17 11:00:00",
                "root", message, "[" + level + "] sample"
        );
    }

    @Test
    void shouldReturnLatestLogsBasedOnLineNumber() {
        List<LogEntry> entries = List.of(
                entry(1, LogLevel.INFO, "first"),
                entry(5, LogLevel.INFO, "fifth"),
                entry(3, LogLevel.INFO, "third"),
                entry(9, LogLevel.INFO, "ninth")
        );

        List<LogEntry> result =
                service.latestByLevel(entries, LogLevel.INFO, 2);

        assertEquals(2, result.size());
        assertEquals(9, result.get(0).getLineNumber());
        assertEquals(5, result.get(1).getLineNumber());
    }

    @Test
    void shouldFilterOnlyRequestedLevel() {
        List<LogEntry> entries = List.of(
                entry(1, LogLevel.INFO, "info"),
                entry(2, LogLevel.ERROR, "error"),
                entry(3, LogLevel.DEBUG, "debug")
        );

        List<LogEntry> result =
                service.latestByLevel(entries, LogLevel.ERROR, 5);

        assertEquals(1, result.size());
        assertEquals(LogLevel.ERROR, result.get(0).getLevel());
    }

    @Test
    void shouldReturnEmptyWhenLevelDoesNotExist() {
        List<LogEntry> entries = List.of(
                entry(1, LogLevel.INFO, "info")
        );

        assertTrue(service.latestByLevel(entries, LogLevel.WARNING, 5).isEmpty());
    }

    @Test
    void shouldRejectZeroLimit() {
        assertThrows(IllegalArgumentException.class,
                () -> service.latestByLevel(List.of(), LogLevel.INFO, 0));
    }

    @Test
    void shouldReturnLatestAcrossAllLevels() {
        List<LogEntry> entries = List.of(
                entry(1, LogLevel.INFO, "one"),
                entry(4, LogLevel.ERROR, "four"),
                entry(2, LogLevel.DEBUG, "two")
        );

        List<LogEntry> result = service.latest(entries, 2);

        assertEquals(List.of(4L, 2L),
                result.stream().map(LogEntry::getLineNumber).toList());
    }
}
