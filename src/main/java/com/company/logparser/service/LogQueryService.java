package com.company.logparser.service;

import com.company.logparser.model.LogEntry;
import com.company.logparser.model.LogLevel;

import java.util.Comparator;
import java.util.List;

public class LogQueryService {

    /**
     * Returns the most recent entries by physical file line number.
     * This is intentionally NOT sorted by timestamp because the assignment
     * says "most recent based on line numbers".
     */
    public List<LogEntry> latestByLevel(List<LogEntry> entries,
                                        LogLevel level,
                                        int limit) {
        validateLimit(limit);

        return entries.stream()
                .filter(entry -> entry.getLevel() == level)
                .sorted(Comparator.comparingLong(LogEntry::getLineNumber).reversed())
                .limit(limit)
                .toList();
    }

    public List<LogEntry> latest(List<LogEntry> entries, int limit) {
        validateLimit(limit);

        return entries.stream()
                .sorted(Comparator.comparingLong(LogEntry::getLineNumber).reversed())
                .limit(limit)
                .toList();
    }

    private void validateLimit(int limit) {
        if (limit <= 0) {
            throw new IllegalArgumentException("Limit must be greater than 0");
        }
    }
}
