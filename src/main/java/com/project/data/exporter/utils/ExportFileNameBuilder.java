package com.project.data.exporter.utils;

import com.project.data.exporter.endpoints.protocol.ExportRequest;
import lombok.experimental.UtilityClass;

import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

@UtilityClass
public class ExportFileNameBuilder {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");

    public String tmpFileNamePrefix(ExportRequest request) {
        return String.format("%s_%s",
                request.getReportName(),
                FORMATTER.format(OffsetDateTime.now())
        );
    }

    public String fullFileName(ExportRequest request) {
        return String.format("%s_%s%s",
                request.getReportName(),
                FORMATTER.format(OffsetDateTime.now()),
                request.getFileFormat().getExtensionSuffix()
        );
    }
}
