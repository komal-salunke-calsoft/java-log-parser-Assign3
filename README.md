# Java Log Parser

A company-level Java application that parses application log files, extracts structured log information, identifies log levels, and provides basic querying/filtering functionality.

The project uses **Java + Maven + JUnit 5** and follows a clean layered folder structure.

---

## 1. Project Overview

This project parses the provided `sample/sample.log` file.

The sample log contains:

* `INFO` logs
* `DEBUG` logs
* `ERROR` logs
* Timestamps
* Logger/class names
* Log messages
* Service/API calls
* Database operations
* Exception/error messages
* ServiceNow incident creation information
* vROps alert processing

Example:

```text
[INFO] 2019-10-17 11:42:26 root() : Incident : True
```

The parser converts valid log lines into structured Java objects.

---

# 2. Technologies Used

| Technology | Version / Purpose                 |
| ---------- | --------------------------------- |
| Java       | 17                                |
| Maven      | 3.9.x                             |
| JUnit      | 5                                 |
| IDE        | IntelliJ IDEA / VS Code / Eclipse |
| Git        | Version control                   |

### Check installed versions

```bash
java -version
```

Expected:

```text
java version "17..."
```

Check Maven:

```bash
mvn -version
```

---

# 3. Project Structure

```text
log-parser-java/
│
├── sample/
│   └── sample.log
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── company/
│   │               └── logparser/
│   │                   │
│   │                   ├── Main.java
│   │                   │
│   │                   ├── exception/
│   │                   │   └── LogParseException.java
│   │                   │
│   │                   ├── model/
│   │                   │   ├── LogEntry.java
│   │                   │   └── LogLevel.java
│   │                   │
│   │                   ├── parser/
│   │                   │   └── LogLineParser.java
│   │                   │
│   │                   └── service/
│   │                       ├── LogFileReader.java
│   │                       └── LogQueryService.java
│   │
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── company/
│       │           └── logparser/
│       │               ├── parser/
│       │               │   └── LogLineParserTest.java
│       │               │
│       │               └── service/
│       │                   └── LogQueryServiceTest.java
│       │
│       └── resources/
│           └── test.log
│
├── .gitignore
├── pom.xml
└── README.md
```

---

# 4. Responsibility of Each Class

## `Main.java`

Application entry point.

Responsible for:

* Starting the application
* Reading the sample log
* Parsing log entries
* Displaying results

Run this class to execute the application.

---

## `LogLevel.java`

Enum containing supported log levels.

```text
INFO
DEBUG
ERROR
WARN
```

---

## `LogEntry.java`

Model class representing one parsed log entry.

Typical information:

```text
timestamp
log level
logger
message
```

Example:

```text
LogEntry {
    timestamp = 2019-10-17 11:42:26
    level = INFO
    logger = root()
    message = Incident : True
}
```

---

## `LogLineParser.java`

Responsible for converting one raw log line into a `LogEntry`.

Example input:

```text
[INFO] 2019-10-17 11:42:26 root() : Incident : True
```

Example output:

```text
LogEntry
```

It also handles invalid log lines using the custom exception.

---

## `LogFileReader.java`

Responsible for:

* Opening the log file
* Reading lines
* Passing lines to the parser
* Returning parsed log entries

---

## `LogQueryService.java`

Provides operations on parsed logs.

Examples:

* Get logs by level
* Get error logs
* Count logs
* Filter logs
* Search messages

---

## `LogParseException.java`

Custom exception used when a log line cannot be parsed correctly.

---

# 5. Sample Log

The project uses:

```text
sample/sample.log
```

The sample contains the complete log provided for the assignment.

It includes examples such as:

```text
[INFO] ... Start parsing the plugin vrops
```

```text
[DEBUG] ... Starting new HTTPS connection
```

```text
[ERROR] ... Unable to initiate rest call
```

```text
[INFO] ... Incident created successfully
```

---

# 6. Maven Configuration

The project uses Maven.

Important file:

```text
pom.xml
```

Maven manages:

* Java compilation
* JUnit dependency
* Testing
* Packaging

---

# 7. How to Run the Project

## Step 1: Open terminal

Go to the project directory:

```powershell
cd D:\calsoft_work\log-parser-java
```

Check files:

```powershell
dir
```

You should see:

```text
pom.xml
src
sample
README.md
.gitignore
```

---

## Step 2: Check Java

```powershell
java -version
```

Java 17 is recommended for this project.

---

## Step 3: Check Maven

```powershell
mvn -version
```

Make sure Maven is installed correctly.

---

# 8. Compile the Project

Run:

```powershell
mvn clean compile
```

If successful, Maven will show:

```text
BUILD SUCCESS
```

This checks whether the Java source code compiles correctly.

---

# 9. Run Unit Tests

Run:

```powershell
mvn test
```

This executes all JUnit test cases.

Expected:

```text
Tests run: ...
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

---

# 10. Run Tests Without Cleaning

You can also simply run:

```powershell
mvn test
```

Use this during normal development.

Use:

```powershell
mvn clean test
```

when you want a completely fresh build.

---

# 11. Run the Application

There are two common ways.

## Option 1: Run from IDE

Open:

```text
src/main/java/com/company/logparser/Main.java
```

Run:

```text
Main.java
```

---

## Option 2: Run from Terminal

If your Maven configuration contains the required execution/plugin configuration:

```powershell
mvn exec:java
```

Otherwise compile first:

```powershell
mvn clean compile
```

and run `Main` from the IDE.

---

# 12. Typical Application Output

The exact output depends on the implementation, but it should show that the log file was successfully processed.

Example:

```text
Starting Log Parser...

Reading file:
sample/sample.log

Log parsing completed.

Total log entries: XXX

INFO logs: XXX
DEBUG logs: XXX
ERROR logs: XXX

Application completed successfully.
```

The important point is that the application should process the supplied `sample.log` without crashing.

---

# 13. Unit Tests

Tests are located in:

```text
src/test/java/
```

Current tests include:

```text
LogLineParserTest.java
LogQueryServiceTest.java
```

---

## Test 1: Log Line Parsing

File:

```text
LogLineParserTest.java
```

Tests whether a valid log line is correctly converted into a `LogEntry`.

Example:

```text
[INFO] 2019-10-17 11:42:26 root() : Incident : True
```

Expected:

```text
Level     = INFO
Timestamp = 2019-10-17 11:42:26
Logger    = root()
Message   = Incident : True
```

---

## Test 2: Invalid Log Line

The parser should reject malformed input.

Example:

```text
This is not a valid log line
```

Expected:

```text
LogParseException
```

---

## Test 3: Query Service

`LogQueryServiceTest.java` tests operations such as:

```text
Get logs by level
Count logs
Filter ERROR logs
Search log messages
```

---

# 14. Test Resource

Test data is stored separately:

```text
src/test/resources/test.log
```

This prevents unit tests from depending completely on the large production sample file.

---

# 15. Complete Test Commands

### Compile

```powershell
mvn clean compile
```

### Run tests

```powershell
mvn test
```

### Clean + test

```powershell
mvn clean test
```

### Package

```powershell
mvn clean package
```

### Skip tests during package

```powershell
mvn clean package -DskipTests
```

Normally, **do not skip tests** during development.

---

# 16. Recommended Development Flow

Whenever you modify the code:

```powershell
mvn clean compile
```

Then:

```powershell
mvn test
```

If everything passes:

```powershell
mvn clean package
```

Then run the application.

---

# 17. Git Commands

Check current status:

```powershell
git status
```

Add changes:

```powershell
git add .
```

Commit:

```powershell
git commit -m "Complete Java log parser implementation"
```

Push:

```powershell
git push origin main
```

Check branches:

```powershell
git branch
```

Check remote:

```powershell
git remote -v
```

---

# 18. Line Ending Warning

You may see:

```text
warning: LF will be replaced by CRLF
```

This is a Windows line-ending warning.

It is **not a Java compilation error**.

For example:

```text
LF will be replaced by CRLF
```

does not mean the project failed.

If:

```text
git add .
```

completes successfully, the files have been staged.

---

# 19. `.gitignore`

The project should not commit generated/build files.

Important entries:

```text
target/
.idea/
*.iml
.vscode/
```

If using an IDE, also avoid committing unnecessary local configuration files.

---

# 20. Important Maven Commands to Remember

| Command               | Purpose                                      |
| --------------------- | -------------------------------------------- |
| `mvn clean`         | Deletes previous build files                 |
| `mvn compile`       | Compiles main Java code                      |
| `mvn test`          | Runs JUnit tests                             |
| `mvn clean test`    | Clean + compile + test                       |
| `mvn package`       | Creates JAR/package                          |
| `mvn clean package` | Clean + build package                        |
| `mvn install`       | Installs package into local Maven repository |

Most frequently used:

```powershell
mvn clean test
```

and:

```powershell
mvn clean package
```

---

# 21. Troubleshooting

## Java not recognized

Error:

```text
'java' is not recognized...
```

Check:

```powershell
java -version
```

Install/configure JDK and `JAVA_HOME`.

---

## Maven not recognized

Error:

```text
'mvn' is not recognized...
```

Install Maven and add Maven's `bin` directory to PATH.

---

## Tests failing

Run:

```powershell
mvn clean test
```

Read the first:

```text
[ERROR]
```

section.

Do not immediately change the code. First identify which test failed.

---

## File not found

If the application expects:

```text
sample/sample.log
```

run it from the project root:

```powershell
cd D:\calsoft_work\log-parser-java
```

Then run the application.

Relative paths depend on the current working directory.

---

# 22. Quick Revision

### Architecture

```text
sample.log
    ↓
LogFileReader
    ↓
LogLineParser
    ↓
LogEntry
    ↓
LogQueryService
    ↓
Main / Output
```

### Exception flow

```text
Invalid log line
       ↓
LogLineParser
       ↓
LogParseException
```

### Testing

```text
JUnit 5
   ↓
LogLineParserTest
LogQueryServiceTest
```

---

# 23. One-Time Setup

After cloning the project:

```powershell
git clone <YOUR_GITHUB_REPOSITORY_URL>
cd log-parser-java
```

Check Java:

```powershell
java -version
```

Check Maven:

```powershell
mvn -version
```

Run:

```powershell
mvn clean test
```

Then:

```powershell
mvn clean package
```

Finally run `Main.java` from the IDE or using the configured Maven execution command.

---

# 24. Daily Commands

For normal development, remember only these:

```powershell
cd D:\calsoft_work\log-parser-java
```

```powershell
mvn clean test
```

```powershell
git status
```

```powershell
git add .
```

```powershell
git commit -m "Update log parser"
```

```powershell
git push origin main
```

---

# 25. Final Verification Checklist

Before submitting the project:

* [ ] `sample/sample.log` exists
* [ ] `pom.xml` exists
* [ ] Main Java code compiles
* [ ] JUnit tests pass
* [ ] `mvn clean test` gives `BUILD SUCCESS`
* [ ] `mvn clean package` gives `BUILD SUCCESS`
* [ ] `Main.java` runs successfully
* [ ] No unnecessary files are committed
* [ ] `.gitignore` exists
* [ ] README is present
* [ ] Code is pushed to GitHub
* [ ] Repository contains the complete source code
* [ ] Test resources are present
* [ ] No passwords/API keys are committed

---

## Final Command Sequence

For a fresh run of the project:

```powershell
cd D:\calsoft_work\log-parser-java

java -version

mvn -version

mvn clean compile

mvn test

mvn clean package
```

If all commands finish with:

```text
BUILD SUCCESS
```

the Maven build and tests are successful.

Then run:

```text
Main.java
```

to execute the log parse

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
