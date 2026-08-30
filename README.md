# Java Log Parser

A clean, testable Java implementation for the log parsing assignment.

## Problem

Parse a log file containing:

- `INFO`
- `WARNING`
- `ERROR`
- `DEBUG`

and display the most recent records.

**Important:** "Most recent" is determined by **physical line number**, not timestamp, because the assignment explicitly asks for recency based on line numbers.

## Sample log format

The supplied `sample.log` follows this format:

```text
[INFO] 2019-10-17 11:19:35 root() : Start parsing the plugin file
[DEBUG] 2019-10-17 11:19:35 asyncio() : Using selector: SelectSelector
[ERROR] 2019-10-17 11:42:40 util.smtp_server() : Error: unable to send email ...
```

## Project structure

```text
log-parser/
├── pom.xml
├── README.md
├── sample/
│   └── sample.log
└── src/
    ├── main/
    │   └── java/com/company/logparser/
    │       ├── Main.java
    │       ├── exception/
    │       │   └── LogParseException.java
    │       ├── model/
    │       │   ├── LogEntry.java
    │       │   └── LogLevel.java
    │       ├── parser/
    │       │   └── LogLineParser.java
    │       └── service/
    │           ├── LogFileReader.java
    │           └── LogQueryService.java
    └── test/
        └── java/com/company/logparser/
            ├── parser/
            │   └── LogLineParserTest.java
            └── service/
                └── LogQueryServiceTest.java
```

## Design

### 1. `LogLevel`

Enum representing the supported log types.

### 2. `LogEntry`

Immutable model containing:

- line number
- log level
- timestamp
- logger name
- message
- original raw line

### 3. `LogLineParser`

Responsible only for converting one raw line into a `LogEntry`.

It uses a regular expression and validates the expected structure.

### 4. `LogFileReader`

Reads the file line-by-line and keeps the physical line number.

Invalid/non-log lines are skipped.

### 5. `LogQueryService`

Contains the business logic.

For example:

```text
latestByLevel(entries, ERROR, 5)
```

filters ERROR records, sorts by line number descending, and returns the latest five.

### 6. `Main`

CLI entry point.

## Requirements

- Java 17+
- Maven 3.8+

Check:

```bash
java -version
mvn -version
```

## Run tests

From the project root:

```bash
mvn clean test
```

Expected result:

```text
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

## Run the application

The simplest approach is to compile and run using your IDE.

In VS Code:

1. Open the `log-parser` folder.
2. Open `Main.java`.
3. Run `Main`.
4. Pass the file path as the first program argument.

Example:

```text
sample/sample.log
```

For a direct command-line run after compilation:

```bash
mvn clean package
```

Then run the compiled classes using your IDE or Java command.

### Recommended arguments

```text
sample/sample.log ERROR 5
```

Meaning:

- file = `sample/sample.log`
- level = `ERROR`
- limit = `5`

You can also run:

```text
sample/sample.log INFO 10
sample/sample.log DEBUG 3
sample/sample.log WARNING 5
```

If no level is supplied, the program prints the latest records for all four levels.

## Expected behavior for the supplied sample

The supplied sample contains INFO, DEBUG and ERROR records. It does not contain a `[WARNING]` record.

Therefore:

```text
WARNING - MOST RECENT LOGS
No logs found.
```

is the correct result.

The final ERROR record in the supplied sample is the SMTP error:

```text
[ERROR] 2019-10-17 11:42:40 util.smtp_server() : Error: unable to send email ...
```

Because it occurs at the end of the file, it has the highest line number among the records in the supplied sample.

## Example output

```text
==============================================
             JAVA LOG PARSER
==============================================
File       : sample/sample.log
Total logs : <number of parsed records>
Limit      : 5

----------------------------------------------
ERROR - MOST RECENT LOGS
----------------------------------------------
Line <n>   | 2019-10-17 11:42:40 | util.smtp_server() : Error: unable to send email ...
Line <n-1> | ...                 | ...
```

The exact line numbers depend on whether blank lines are retained in the file. This implementation counts physical file lines, including blank lines, so line numbers remain faithful to the source file.

## JUnit coverage

Tests cover:

1. INFO parsing
2. ERROR parsing with special characters
3. DEBUG parsing
4. invalid line handling
5. empty line handling
6. WARN -> WARNING mapping
7. latest records by line number
8. filtering by log level
9. no matching records
10. invalid limit
11. latest records across all levels

## Error handling

The implementation handles:

- invalid log level
- invalid limit
- missing/unreadable file
- malformed log lines
- empty lines
- empty result sets

## Why this is company-level

The implementation separates responsibilities:

```text
Main
  ↓
LogFileReader
  ↓
LogLineParser
  ↓
LogEntry
  ↓
LogQueryService
```

This makes the code:

- maintainable
- testable
- reusable
- easy to extend
- independent of the console UI

The business logic is not placed directly inside `main()`.

## Possible future improvements

For a production version, the next improvements could be:

- SLF4J/Logback application logging
- configurable regex patterns
- JSON output
- CSV export
- streaming for very large files
- invalid-line report
- configuration file
- parallel processing for multiple log files
- REST API wrapper
