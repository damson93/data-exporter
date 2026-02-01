package com.project.data.exporter.service;

import com.project.data.exporter.AbstractIntegrationTest;
import com.project.data.exporter.db_model.ExportProcess;
import com.project.data.exporter.db_model.ExportProcessStatus;
import com.project.data.exporter.db_model.FileFormat;
import com.project.data.exporter.endpoints.protocol.ExportRequest;
import com.project.data.exporter.endpoints.protocol.ExportSource;
import com.project.data.exporter.exceptions.ExceededXlsxRowLimitException;
import com.project.data.exporter.exceptions.FileDownloadException;
import com.project.data.exporter.repository.ExportProcessRepository;
import io.minio.GetObjectResponse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.io.ByteArrayInputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SuppressWarnings("java:S5778")
class ExportServiceTest extends AbstractIntegrationTest {

    @Autowired
    private ExportService exportService;

    @Autowired
    private ExportProcessRepository exportProcessRepository;

    @MockBean
    private ExportJobExecutionService exportJobExecutionService;

    @MockBean
    private MinioStorageService minioStorageService;

    @BeforeEach
    void setUp() {
        exportProcessRepository.deleteAll();
    }

    @AfterEach
    void cleanUp() {
        exportProcessRepository.deleteAll();
    }

    @Test
    void shouldStartExportProcessAndTriggerAsyncJob() {
        // given
        final var exportSource = ExportSource.CUSTOMERS;
        final var exportRequest = buildExportRequest(FileFormat.CSV);

        // when
        final var uuid = exportService.startExportProcess(exportSource, exportRequest);

        // then
        final var process = exportProcessRepository.findByUuid(uuid).orElseThrow();
        assertEquals(ExportProcessStatus.IN_PROGRESS, process.getStatus());

        verify(exportJobExecutionService).asyncExportToFile(any(), eq(exportSource), eq(exportRequest));
    }

    @Test
    void shouldThrowExceptionIfXlsxRowLimitExceeded() {
        // given
        final var exportSource = ExportSource.CUSTOMERS;
        final var exportRequest = buildExportRequest(FileFormat.XLSX);

        when(exportJobExecutionService.isXlsxRowLimitExceeded(exportSource))
                .thenReturn(true);

        // expect
        assertThrows(ExceededXlsxRowLimitException.class, () -> exportService.startExportProcess(exportSource, exportRequest));

        // then
        List<ExportProcess> all = exportProcessRepository.findAll();
        assertEquals(1, all.size());
        assertEquals(ExportProcessStatus.FAILED, all.get(0).getStatus());

        verify(exportJobExecutionService, never()).asyncExportToFile(any(), any(), any());
    }

    @Test
    void shouldStartExportProcessAndTriggerAsyncJobWhenXlsxLimitNotExceed() {
        // given
        final var exportSource = ExportSource.CUSTOMERS;
        final var exportRequest = buildExportRequest(FileFormat.XLSX);

        when(exportJobExecutionService.isXlsxRowLimitExceeded(exportSource))
                .thenReturn(false);

        // expect
        final var uuid = exportService.startExportProcess(exportSource, exportRequest);

        // then
        final var process = exportProcessRepository.findByUuid(uuid).orElseThrow();
        assertEquals(ExportProcessStatus.IN_PROGRESS, process.getStatus());

        verify(exportJobExecutionService).asyncExportToFile(any(), any(), any());
    }

    @Test
    void shouldReturnExportProcessStatus() {
        // given
        final var process = ExportProcess.start(FileFormat.CSV);
        exportProcessRepository.saveAndFlush(process);

        // when
        final var status = exportService.checkStatus(process.getUuid());

        // then
        assertEquals(ExportProcessStatus.IN_PROGRESS, status);
    }

    @Test
    void shouldDownloadReportSuccessfully() {
        // given
        final var process = ExportProcess.start(FileFormat.CSV);
        process.markAsDone("file.csv", "http://mock-url");
        exportProcessRepository.saveAndFlush(process);

        byte[] fileData = "test,data".getBytes();
        final var fileStream = new ByteArrayInputStream(fileData);

        when(minioStorageService.downloadFileFromMinio(process.getFileName()))
                .thenReturn(new GetObjectResponse(null, null, null, null, fileStream));

        // when
        ResponseEntity<InputStreamResource> response = exportService.downloadReport(process.getUuid());

        // then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(FileFormat.CSV.getContentType(), response.getHeaders().getContentType().toString());
        assertNotNull(response.getBody());
    }

    @Test
    void shouldThrowFileDownloadExceptionOnError() {
        // given
        final var process = ExportProcess.start(FileFormat.CSV);
        process.markAsDone("file.csv", "http://mock-url");
        exportProcessRepository.saveAndFlush(process);

        when(minioStorageService.downloadFileFromMinio(process.getFileName()))
                .thenThrow(new RuntimeException("Minio down"));

        // then
        assertThrows(FileDownloadException.class, () -> exportService.downloadReport(process.getUuid()));
    }

    private ExportRequest buildExportRequest(FileFormat fileFormat) {
        final var request = new ExportRequest();
        request.setReportName("Report");
        request.setFileFormat(fileFormat);
        return request;
    }
}

