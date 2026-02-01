package com.project.data.exporter.writer;

import com.project.data.exporter.db_model.FileFormat;
import com.project.data.exporter.dto.HeaderTranslation;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.Map;

import static com.project.data.exporter.writer.DataParseUtils.parseCellValue;

@Slf4j
public class XlsxExportFileWriter implements ExportFileWriter {

    private final File file;
    private final Workbook workbook;
    private final Sheet sheet;
    private final HeaderTranslation headers;
    private int currentRow = 1;

    public XlsxExportFileWriter(String fileNamePrefix, HeaderTranslation headers) throws IOException {
        this.file = File.createTempFile(fileNamePrefix, FileFormat.XLSX.getExtensionSuffix());
        this.workbook = new XSSFWorkbook();
        this.sheet = workbook.createSheet("Export");
        this.headers = headers;

        final var headerRow = sheet.createRow(0);
        final var translatedHeaders = headers.translatedHeaders();
        for (int i = 0; i < translatedHeaders.length; i++) {
            headerRow.createCell(i).setCellValue(translatedHeaders[i]);
        }
    }

    @Override
    public void writeRows(List<Map<String, Object>> rows) {
        for (Map<String, Object> rowData : rows) {
            final var row = sheet.createRow(currentRow++);
            int cellIndex = 0;
            for (var header : headers.columnKeys()) {
                Object val = rowData.get(header);
                if (val != null) {
                    row.createCell(cellIndex).setCellValue(parseCellValue(val));
                }
                cellIndex++;
            }
        }
    }

    @Override
    public File finish() throws IOException {
        try (FileOutputStream fos = new FileOutputStream(file)) {
            workbook.write(fos);
        }
        workbook.close();
        return file;
    }

    @Override
    public void deleteTmpFile() {
        try {
            Files.deleteIfExists(file.toPath());
            log.info("Temporary export file {} deleted successfully.", file.getAbsolutePath());
        } catch (IOException e) {
            log.warn("Failed to delete temporary export file {}: {}", file.getAbsolutePath(), e.getMessage(), e);
        }
    }

}
