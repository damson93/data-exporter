package com.project.data.exporter.service;

import com.project.data.exporter.db_model.ExportProcess;
import com.project.data.exporter.repository.ExportProcessRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExportedDataRemovalService {

    @Value("${app.minio.hours-to-keep-files:24}")
    private long hoursToKeepFiles;
    private final MinioStorageService minioStorageService;
    private final ExportProcessRepository exportProcessRepository;

    public void removeExportedFilesOlderThan24h() {
        log.info("Removing exported files");
        List<ExportProcess> oldFiles = findByCreatedAtBefore(hoursToKeepFiles);
        oldFiles.forEach(this::removeOldFilesFromMinio);
        exportProcessRepository.deleteAll(oldFiles);
    }

    private List<ExportProcess> findByCreatedAtBefore(long hours) {
        final var limit = OffsetDateTime.now().minusHours(hours);
        return exportProcessRepository.findByCreationDateIsBefore(limit);
    }

    private void removeOldFilesFromMinio(ExportProcess process) {
        final var fileName = process.getFileName();
        if (fileName != null) {
            try {
                minioStorageService.deleteFileFromMinio(fileName);
                log.info("File '{}' deleted from Minio", fileName);
            } catch (Exception e) {
                log.info("File '{}' could not be deleted from Minio: {}", fileName, e.getMessage());
            }
        }
    }
}