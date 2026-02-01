package com.project.data.exporter.service;

import com.project.data.exporter.config.HeaderTranslationConfig;
import com.project.data.exporter.db_model.ExportProcess;
import com.project.data.exporter.endpoints.protocol.ExportRequest;
import com.project.data.exporter.endpoints.protocol.ExportSource;
import com.project.data.exporter.exceptions.ExportProcessNotFoundException;
import com.project.data.exporter.provider.ExportDataProvider;
import com.project.data.exporter.repository.ExportProcessRepository;
import com.project.data.exporter.utils.ExportFileNameBuilder;
import com.project.data.exporter.writer.ExportFileWriterFactory;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExportJobExecutionService {

    private static final int XLSX_MAX_ROWS = 1048576;

    @Value("${app.export.pageSize:1000}")
    private int pageSize;

    private final ExportProcessRepository exportProcessRepository;
    private final MinioStorageService minioStorageService;
    private final HeaderTranslationConfig headerTranslationConfig;
    private final ExportFileWriterFactory exportFileWriterFactory;
    private final Map<ExportSource, ExportDataProvider> exportDataProviders;

    @Async
    public void asyncExportToFile(Long exportProcessId, ExportSource exportSource, ExportRequest request) {
        final var process = loadExportProcess(exportProcessId);
        try {
            final var provider = getDataProvider(exportSource);
            final var headers = headerTranslationConfig.resolve(exportSource, request.getLanguage());
            final var writer = exportFileWriterFactory.getWriter(request, headers);

            log.info("[{}] Starting export for source: {}. Format: {}", exportProcessId, exportSource, request.getFileFormat());

            long totalElements = provider.countData();
            long totalPages = (long) Math.ceil((double) totalElements / pageSize);

            for (int currentPage = 1; currentPage <= totalPages; currentPage++) {
                var dataPage = provider.fetchData(request, currentPage, pageSize);
                writer.writeRows(dataPage);
            }

            final var file = writer.finish();
            final var fileName = ExportFileNameBuilder.fullFileName(request);
            final var fileUrl = minioStorageService.saveFileToMinio(file, fileName, request.getFileFormat());

            process.markAsDone(fileName, fileUrl);
            exportProcessRepository.saveAndFlush(process);

            writer.deleteTmpFile();
            log.info("Export process {} finished. File: {}", exportProcessId, fileUrl);

        } catch (Exception e) {
            log.error("Error in export process {}: {}", exportProcessId, e.getMessage(), e);
            process.markAsFailed();
            exportProcessRepository.saveAndFlush(process);
        }
    }

    public boolean isXlsxRowLimitExceeded(ExportSource exportSource) {
        long total = getDataProvider(exportSource).countData();
        return total > (XLSX_MAX_ROWS - 1);
    }

    private ExportDataProvider getDataProvider(ExportSource exportSource) {
        return Optional.ofNullable(exportDataProviders.get(exportSource))
                .orElseThrow(() -> new IllegalArgumentException(MessageFormat.format("No data provider found for export source: {0}", exportSource)));
    }

    private ExportProcess loadExportProcess(Long exportProcessId) {
        return exportProcessRepository.findById(exportProcessId)
                .orElseThrow(() -> new ExportProcessNotFoundException(MessageFormat.format("Export process not found for ID: {0}", exportProcessId)));
    }

}
