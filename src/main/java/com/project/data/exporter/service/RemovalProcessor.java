package com.project.data.exporter.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RemovalProcessor {

    private final ExportedDataRemovalService exportedDataRemovalService;

    public void processRemovingFiles() {
        exportedDataRemovalService.removeExportedFilesOlderThan24h();
    }
}
