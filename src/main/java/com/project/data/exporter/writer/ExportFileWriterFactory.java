package com.project.data.exporter.writer;

import com.project.data.exporter.dto.HeaderTranslation;
import com.project.data.exporter.endpoints.protocol.ExportRequest;
import com.project.data.exporter.utils.ExportFileNameBuilder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Slf4j
@Component
public class ExportFileWriterFactory {

    public ExportFileWriter getWriter(ExportRequest request, HeaderTranslation headers) throws IOException {
        final var fileNamePrefix = ExportFileNameBuilder.tmpFileNamePrefix(request);
        return switch (request.getFileFormat()) {
            case CSV -> new CsvExportFileWriter(fileNamePrefix, headers);
            case XLSX -> new XlsxExportFileWriter(fileNamePrefix, headers);
        };
    }
}
