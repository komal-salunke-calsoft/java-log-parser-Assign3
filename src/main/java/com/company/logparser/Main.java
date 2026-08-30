package com.company.logparser;

import com.company.logparser.model.LogEntry;
import com.company.logparser.model.LogLevel;
import com.company.logparser.parser.LogLineParser;
import com.company.logparser.service.LogFileReader;
import com.company.logparser.service.LogQueryService;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class Main {

    private static final int DEFAULT_LIMIT = 5;

    public static void main(String[] args) {
        if (args.length < 1 || args.length > 3) {
            printUsage();
            return;
        }

        Path file = Path.of(args[0]);
        LogLevel level = null;
        int limit = DEFAULT_LIMIT;

        try {
            if (args.length >= 2) {
                level = LogLevel.fromString(args[1]);
            }

            if (args.length == 3) {
                limit = Integer.parseInt(args[2]);
            }

            LogFileReader reader = new LogFileReader(new LogLineParser());
            LogQueryService service = new LogQueryService();

            List<LogEntry> entries = reader.read(file);

            System.out.println("==============================================");
            System.out.println("             JAVA LOG PARSER");
            System.out.println("==============================================");
            System.out.println("File       : " + file);
            System.out.println("Total logs : " + entries.size());
            System.out.println("Limit      : " + limit);
            System.out.println();

            if (level == null) {
                for (LogLevel logLevel : LogLevel.values()) {
                    printResults(logLevel,
                            service.latestByLevel(entries, logLevel, limit));
                }
            } else {
                printResults(level, service.latestByLevel(entries, level, limit));
            }

        } catch (IOException e) {
            System.err.println("ERROR: Unable to read file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("ERROR: Limit must be a valid integer.");
        } catch (IllegalArgumentException e) {
            System.err.println("ERROR: " + e.getMessage());
        }
    }

    private static void printResults(LogLevel level, List<LogEntry> results) {
        System.out.println("----------------------------------------------");
        System.out.println(level + " - MOST RECENT LOGS");
        System.out.println("----------------------------------------------");

        if (results.isEmpty()) {
            System.out.println("No logs found.");
            return;
        }

        // Display newest line first.
        results.forEach(entry ->
                System.out.println(String.format(
                        "Line %-5d | %s | %s() : %s",
                        entry.getLineNumber(),
                        entry.getTimestamp(),
                        entry.getLogger(),
                        entry.getMessage()
                ))
        );
    }

    private static void printUsage() {
        System.out.println("""
                Usage:
                  mvn exec:java -Dexec.mainClass="com.company.logparser.Main" \\
                      -Dexec.args="sample/sample.log INFO 5"

                Arguments:
                  1. log-file-path   Required
                  2. log-level       Optional: INFO, WARNING, ERROR, DEBUG
                  3. limit           Optional: number of latest records (default 5)

                Examples:
                  ... "sample/sample.log"
                  ... "sample/sample.log ERROR 3"
                  ... "sample/sample.log DEBUG 10"
                """);
    }
}
