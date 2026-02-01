package com.project.data.exporter.writer;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Timestamp;
import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class DataParseUtilsTest {

    @Test
    void testParseCellValue_Null() {
        String result = DataParseUtils.parseCellValue(null);
        assertEquals("", result);
    }

    @Test
    void testParseCellValue_StringArray() {
        String[] input = {"one", "two", "three"};
        String result = DataParseUtils.parseCellValue(input);
        assertEquals("one, two, three", result);
    }

    @Test
    void testParseCellValue_TimestampArray() {
        Timestamp ts1 = Timestamp.from(Instant.parse("2024-01-01T10:15:30.00Z"));
        Timestamp ts2 = Timestamp.from(Instant.parse("2024-01-02T12:00:00.00Z"));
        Timestamp[] input = {ts1, ts2};
        String result = DataParseUtils.parseCellValue(input);
        assertEquals("2024-01-01_10:15, 2024-01-02_12:00", result);
    }

    @Test
    void testParseCellValue_SingleTimestamp_TruncatedToMinutes() {
        final var input = Timestamp.from(Instant.parse("2025-07-31T14:33:45Z"));
        final var result = DataParseUtils.parseCellValue(input);
        assertEquals("2025-07-31_14:33", result);
    }

    @Test
    void testParseCellValue_TimestampArray_TruncatedToMinutes() {
        final var ts1 = Timestamp.from(Instant.parse("2025-07-30T09:45:12Z"));
        final var ts2 = Timestamp.from(Instant.parse("2025-07-30T10:05:55Z"));
        Timestamp[] input = {ts1, ts2};
        String result = DataParseUtils.parseCellValue(input);
        assertEquals("2025-07-30_09:45, 2025-07-30_10:05", result);
    }

    @Test
    void testParseCellValue_OtherType() {
        Integer value = 42;
        String result = DataParseUtils.parseCellValue(value);
        assertEquals("42", result);
    }
}
