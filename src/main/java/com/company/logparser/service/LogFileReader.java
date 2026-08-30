package com.company.logparser.service;

import com.company.logparser.model.LogEntry;
import com.company.logparser.parser.LogLineParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LogFileReader {
    private final LogLineParser parser;

    public LogFileReader(LogLineParser parser) {
        this.parser = parser;
    }

    public List<LogEntry> read(Path file) throws IOException {
        List<LogEntry> entries = new ArrayList<>();

        try (var lines = Files.lines(file)) {
            var iterator = lines.iterator();
            long lineNumber = 0;

            while (iterator.hasNext()) {
                String line = iterator.next();
                lineNumber++;

                // Ignore blank lines so the parser can process real log records.
                if (line.isBlank()) {
                    continue;
                }

                if (parser.isValid(line)) {
                    entries.add(parser.parse(line, lineNumber));
                }
                // Non-log/invalid lines are ignored deliberately.
                // A production parser could report them separately.
            }
        }

        return entries;
    }
}
