package com.project.data.exporter.writer;

import lombok.experimental.UtilityClass;

import java.sql.Timestamp;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.stream.Collectors;

@UtilityClass
public class DataParseUtils {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH:mm").withZone(ZoneOffset.UTC);

    public static String parseCellValue(Object value) {
        if (value == null) {
            return "";
        } else if (value instanceof String[] arr) {
            return String.join(", ", arr);
        } else if (value instanceof Timestamp[] arr) {
            return Arrays.stream(arr)
                    .map(ts -> DATE_TIME_FORMATTER.format(ts.toInstant()))
                    .collect(Collectors.joining(", "));
        } else if (value instanceof Timestamp timestamp) {
            return DATE_TIME_FORMATTER.format(timestamp.toInstant());
        } else {
            return value.toString();
        }
    }
}
