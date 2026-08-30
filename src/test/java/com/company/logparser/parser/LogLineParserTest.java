package com.company.logparser.parser;

import com.company.logparser.exception.LogParseException;
import com.company.logparser.model.LogLevel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LogLineParserTest {

    private final LogLineParser parser = new LogLineParser();

    @Test
    void shouldParseInfoLog() {
        String line = "[INFO] 2019-10-17 11:19:35 root() : Start parsing the plugin file";

        var result = parser.parse(line, 1);

        assertEquals(1, result.getLineNumber());
        assertEquals(LogLevel.INFO, result.getLevel());
        assertEquals("2019-10-17 11:19:35", result.getTimestamp());
        assertEquals("root", result.getLogger());
        assertEquals("Start parsing the plugin file", result.getMessage());
    }

    @Test
    void shouldParseErrorLogContainingUrlAndSpecialCharacters() {
        String line = "[ERROR] 2019-10-17 11:42:40 util.smtp_server() : Error: unable to send email (535, b'5.7.8 Username and Password not accepted.')";

        var result = parser.parse(line, 99);

        assertEquals(LogLevel.ERROR, result.getLevel());
        assertEquals("util.smtp_server", result.getLogger());
        assertTrue(result.getMessage().contains("Username and Password"));
    }

    @Test
    void shouldParseDebugLog() {
        String line = "[DEBUG] 2019-10-17 11:42:04 urllib3.connectionpool() : Starting new HTTPS connection (1): 172.30.9.184:443";

        var result = parser.parse(line, 10);

        assertEquals(LogLevel.DEBUG, result.getLevel());
        assertEquals("urllib3.connectionpool", result.getLogger());
    }

    @Test
    void shouldRejectInvalidLine() {
        assertThrows(LogParseException.class,
                () -> parser.parse("this is not a log line", 4));
    }

    @Test
    void shouldRejectEmptyLine() {
        assertThrows(LogParseException.class,
                () -> parser.parse("", 5));
    }

    @Test
    void shouldAcceptWarnAsWarning() {
        String line = "[WARN] 2019-10-17 11:00:00 root() : Something happened";

        assertEquals(LogLevel.WARNING,
                parser.parse(line, 1).getLevel());
    }
}
