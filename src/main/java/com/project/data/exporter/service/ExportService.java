package com.project.data.exporter.service;

import com.project.data.exporter.db_model.ExportProcess;
import com.project.data.exporter.db_model.ExportProcessStatus;
import com.project.data.exporter.endpoints.protocol.ExportRequest;
import com.project.data.exporter.endpoints.protocol.ExportSource;
import com.project.data.exporter.exceptions.ExceededXlsxRowLimitException;
import com.project.data.exporter.exceptions.ExportProcessNotFoundException;
import com.project.data.exporter.exceptions.FileDownloadException;
import com.project.data.exporter.repository.ExportProcessRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.text.MessageFormat;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExportService {

    private final ExportJobExecutionService exportJobExecutionService;
    private final ExportProcessRepository exportProcessRepository;
    private final MinioStorageService minioStorageService;

    public String startExportProcess(ExportSource exportSource, ExportRequest request) {
        final var process = ExportProcess.start(request.getFileFormat());
        log.info("Start export process with UUID: {} and exportSource: {}", process.getUuid(), exportSource);
        if (request.shouldValidateXlsxRowLimit() && exportJobExecutionService.isXlsxRowLimitExceeded(exportSource)) {
            process.markAsFailed();
            exportProcessRepository.saveAndFlush(process);
            log.warn("Export process with UUID: {} exceeded XLSX row limit for exportSource: {}", process.getUuid(), exportSource);
            throw new ExceededXlsxRowLimitException();
        }
        final var savedProcess = exportProcessRepository.saveAndFlush(process);
        exportJobExecutionService.asyncExportToFile(savedProcess.getId(), exportSource, request);
        return savedProcess.getUuid();
    }

    public ExportProcessStatus checkStatus(String uuid) {
        return loadExportProcess(uuid).getStatus();
    }

    public ResponseEntity<InputStreamResource> downloadReport(String uuid) {
        final var process = loadExportProcess(uuid);
        try {
            final var fileStream = new InputStreamResource(minioStorageService.downloadFileFromMinio(process.getFileName()));
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(process.getFileFormat().getContentType()))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + process.getFileName() + "\"")
                    .body(fileStream);
        } catch (Exception ex) {
            log.error("Problem with downloading file", ex);
            throw new FileDownloadException(process.getFileName());
        }
    }

    private ExportProcess loadExportProcess(String uuid) {
        return exportProcessRepository.findByUuid(uuid)
                .orElseThrow(() -> new ExportProcessNotFoundException(MessageFormat.format("Export process with UUID {0} not found", uuid)));
    }
}
