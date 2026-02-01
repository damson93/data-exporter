package com.project.data.exporter.endpoints;

import com.project.data.exporter.service.RemovalProcessor;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ExportedDataRemovalController {

    private final RemovalProcessor removalProcessor;

    @Operation(summary = "Cleanup exported data older than 24 hours")
    @DeleteMapping("/api/v1/export/cleanup")
    public void cleanupProcess() {
        removalProcessor.processRemovingFiles();
    }

}
