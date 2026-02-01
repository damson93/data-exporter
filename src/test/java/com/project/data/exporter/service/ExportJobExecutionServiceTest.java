package com.project.data.exporter.service;

import com.project.data.exporter.AbstractIntegrationTest;
import com.project.data.exporter.db_model.ExportProcess;
import com.project.data.exporter.db_model.ExportProcessStatus;
import com.project.data.exporter.db_model.FileFormat;
import com.project.data.exporter.endpoints.protocol.ExportRequest;
import com.project.data.exporter.endpoints.protocol.ExportSource;
import com.project.data.exporter.endpoints.protocol.Language;
import com.project.data.exporter.repository.ExportProcessRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SuppressWarnings("java:S2925")
class ExportJobExecutionServiceTest extends AbstractIntegrationTest {

    @Autowired
    private ExportJobExecutionService exportJobExecutionService;

    @Autowired
    private ExportProcessRepository exportProcessRepository;

    @MockBean
    private MinioStorageService minioStorageService;

    @BeforeEach
    void setUp() {
        exportProcessRepository.deleteAll();
        ReflectionTestUtils.setField(exportJobExecutionService, "pageSize", 3);
    }

    @AfterEach
    void cleanUp() {
        exportProcessRepository.deleteAll();
    }

    @Test
    void shouldExportCsvWithCustomersAndPersistAsDone() throws InterruptedException {
        // given
        final var process = exportProcessRepository.saveAndFlush(ExportProcess.start(FileFormat.CSV));
        final var request = new ExportRequest();
        request.setReportName("Report");
        request.setFileFormat(FileFormat.CSV);
        request.setLanguage(Language.EN);

        when(minioStorageService.saveFileToMinio(any(), any(), any()))
                .thenReturn("http://minio/file.csv");

        // when
        exportJobExecutionService.asyncExportToFile(process.getId(), ExportSource.CUSTOMERS, request);

        Thread.sleep(2000);

        // then
        final var updated = exportProcessRepository.findById(process.getId()).orElseThrow();
        assertThat(updated.getStatus()).isEqualTo(ExportProcessStatus.DONE);
        assertThat(updated.getFileUrl()).isEqualTo("http://minio/file.csv");
        assertThat(updated.getFileName()).isNotBlank();
    }

    @Test
    void shouldExportXlsxWithOrdersAndPersistAsDone() throws InterruptedException {
        // given
        final var process = exportProcessRepository.saveAndFlush(ExportProcess.start(FileFormat.XLSX));
        final var request = new ExportRequest();
        request.setReportName("Report");
        request.setFileFormat(FileFormat.XLSX);
        request.setLanguage(Language.PL);
        request.setSortBy("payment_status");

        when(minioStorageService.saveFileToMinio(any(), any(), any()))
                .thenReturn("http://minio/file.csv");

        // when
        exportJobExecutionService.asyncExportToFile(process.getId(), ExportSource.ORDERS, request);

        Thread.sleep(2000);

        // then
        final var updated = exportProcessRepository.findById(process.getId()).orElseThrow();
        assertThat(updated.getStatus()).isEqualTo(ExportProcessStatus.DONE);
        assertThat(updated.getFileUrl()).isEqualTo("http://minio/file.csv");
        assertThat(updated.getFileName()).isNotBlank();
    }
}
