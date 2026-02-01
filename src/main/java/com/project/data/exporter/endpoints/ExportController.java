package com.project.data.exporter.endpoints;

import com.project.data.exporter.db_model.ExportProcessStatus;
import com.project.data.exporter.endpoints.protocol.ExportRequest;
import com.project.data.exporter.endpoints.protocol.ExportSource;
import com.project.data.exporter.service.ExportService;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequiredArgsConstructor
class ExportController {

    private final ExportService exportService;

    @PostMapping("/api/v1/export/{exportSource}")
    public String startExportProcess(@PathVariable ExportSource exportSource, @Valid @RequestBody ExportRequest request) {
        return exportService.startExportProcess(exportSource, request);
    }

    @GetMapping("/api/v1/export/status/{uuid}")
    public ExportProcessStatus checkStatus(@PathVariable String uuid) {
        return exportService.checkStatus(uuid);
    }

    @GetMapping("/api/v1/export/download/{uuid}")
    public ResponseEntity<InputStreamResource> downloadReport(@PathVariable String uuid) {
        return exportService.downloadReport(uuid);
    }

}
