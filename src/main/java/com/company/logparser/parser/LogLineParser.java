package com.company.logparser.parser;

import com.company.logparser.exception.LogParseException;
import com.company.logparser.model.LogEntry;
import com.company.logparser.model.LogLevel;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LogLineParser {

    /*
     * Expected format:
     * [LEVEL] yyyy-MM-dd HH:mm:ss logger() : message
     *
     * Example:
     * [INFO] 2019-10-17 11:19:35 root() : Candidate tickets : [...]
     */
    private static final Pattern LOG_PATTERN = Pattern.compile(
            "^\\[(INFO|WARNING|WARN|ERROR|DEBUG)]\\s+" +
            "(\\d{4}-\\d{2}-\\d{2}\\s+\\d{2}:\\d{2}:\\d{2})\\s+" +
            "(.+?)\\(\\)\\s*:\\s*(.*)$"
    );

    public LogEntry parse(String line, long lineNumber) {
        if (line == null || line.isBlank()) {
            throw new LogParseException("Line " + lineNumber + " is empty");
        }

        Matcher matcher = LOG_PATTERN.matcher(line);

        if (!matcher.matches()) {
            throw new LogParseException(
                    "Invalid log format at line " + lineNumber + ": " + line);
        }

        LogLevel level = LogLevel.fromString(matcher.group(1));

        return new LogEntry(
                lineNumber,
                level,
                matcher.group(2),
                matcher.group(3),
                matcher.group(4),
                line
        );
    }

    public boolean isValid(String line) {
        return line != null && LOG_PATTERN.matcher(line).matches();
    }
}
