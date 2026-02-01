package com.project.data.exporter.writer;

import com.project.data.exporter.db_model.FileFormat;
import com.project.data.exporter.dto.HeaderTranslation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import org.springframework.util.CollectionUtils;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;

import static com.project.data.exporter.writer.DataParseUtils.parseCellValue;

@Slf4j
public class CsvExportFileWriter implements ExportFileWriter {

    private final File file;
    private final HeaderTranslation headers;
    private final CSVPrinter printer;

    public CsvExportFileWriter(String fileNamePrefix, HeaderTranslation headers) throws IOException {
        this.file = File.createTempFile(fileNamePrefix, FileFormat.CSV.getExtensionSuffix());
        this.headers = headers;
        this.printer = initPrinter();
    }

    @Override
    public void writeRows(List<Map<String, Object>> rows) throws IOException {
        if (CollectionUtils.isEmpty(rows)) {
            return;
        }

        for (Map<String, Object> row : rows) {
            final var values = headers.columnKeys().stream()
                    .map(key -> parseCellValue(row.get(key)))
                    .toList();
            printer.printRecord(values);
        }
    }

    @Override
    public File finish() throws IOException {
        printer.flush();
        printer.close();
        return file;
    }

    @Override
    public void deleteTmpFile() {
        try {
            if (file != null) {
                boolean deleted = Files.deleteIfExists(file.toPath());
                if (deleted) {
                    log.info("Temporary export file {} deleted successfully.", file.getAbsolutePath());
                }
            }
        } catch (IOException e) {
            log.warn("Failed to delete temporary export file: {}", e.getMessage());
        }
    }

    private CSVPrinter initPrinter() throws IOException {
        var csvFormat = CSVFormat.Builder.create(CSVFormat.DEFAULT)
                .setHeader(headers.translatedHeaders())
                .build();
        var writer = Files.newBufferedWriter(file.toPath(), StandardCharsets.UTF_8);
        try {
            return new CSVPrinter(writer, csvFormat);
        } catch (Exception e) {
            log.error("Failed to initialize CSVPrinter for file: {}", file.getName(), e);
            writer.close();
            throw e;
        }
    }
}
