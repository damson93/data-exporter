package com.project.data.exporter.endpoints;

import com.project.data.exporter.AbstractIntegrationTest;
import com.project.data.exporter.db_model.ExportProcessStatus;
import com.project.data.exporter.db_model.FileFormat;
import com.project.data.exporter.endpoints.protocol.ExportRequest;
import com.project.data.exporter.endpoints.protocol.ExportSource;
import com.project.data.exporter.exceptions.ExceededXlsxRowLimitException;
import com.project.data.exporter.service.ExportService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ExportControllerTest extends AbstractIntegrationTest {

    @MockBean
    private ExportService exportService;

    private static final String TENANT_HEADER = "X-Tenant-Id";
    private static final String TENANT_ID = "testTenant";

    @Test
    void shouldStartExportProcess() throws Exception {
        // given
        final var exportSource = ExportSource.CUSTOMERS;
        final var request = new ExportRequest();
        request.setReportName("Test Report");
        request.setFileFormat(FileFormat.CSV);

        final var fakeUuid = UUID.randomUUID().toString();
        Mockito.when(exportService.startExportProcess(eq(exportSource), any(ExportRequest.class))).thenReturn(fakeUuid);

        // when
        mockMvc.perform(post("/api/v1/export/{exportSource}", exportSource)
                        .header(TENANT_HEADER, TENANT_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(content().string(fakeUuid));

        // then
        Mockito.verify(exportService).startExportProcess(eq(exportSource), any(ExportRequest.class));
    }

    @Test
    void shouldHandleExceededXlsxRowLimitException() throws Exception {
        // given
        final var exportSource = ExportSource.CUSTOMERS;
        final var request = new ExportRequest();
        request.setReportName("Report");
        request.setFileFormat(FileFormat.XLSX);

        final var exception = new ExceededXlsxRowLimitException();

        Mockito.when(exportService.startExportProcess(eq(exportSource), any(ExportRequest.class)))
                .thenThrow(exception);

        // when + then
        mockMvc.perform(post("/api/v1/export/{exportSource}", exportSource)
                        .header(TENANT_HEADER, TENANT_ID)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.code").value(exception.getErrorCode()))
                .andExpect(jsonPath("$.message").value(exception.getMessage()));
    }

    @Test
    void shouldCheckExportStatus() throws Exception {
        // given
        final var uuid = UUID.randomUUID().toString();

        final var status = ExportProcessStatus.IN_PROGRESS;
        Mockito.when(exportService.checkStatus(uuid)).thenReturn(status);

        // when
        mockMvc.perform(get("/api/v1/export/status/{uuid}", uuid)
                        .header(TENANT_HEADER, TENANT_ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").value(status.toString()));

        // then
        Mockito.verify(exportService).checkStatus(uuid);
    }

    @Test
    void shouldDownloadReport() throws Exception {
        // given
        final var uuid = UUID.randomUUID().toString();

        byte[] fakeFileContent = "fake file content".getBytes(StandardCharsets.UTF_8);
        final var inputStream = new ByteArrayInputStream(fakeFileContent);
        final var resource = new InputStreamResource(inputStream);

        final var responseEntity = ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"test.csv\"")
                .body(resource);

        Mockito.when(exportService.downloadReport(uuid)).thenReturn(responseEntity);

        // when
        mockMvc.perform(get("/api/v1/export/download/{uuid}", uuid)
                        .header(TENANT_HEADER, TENANT_ID))
                .andExpect(status().isOk())
                .andExpect(header().string(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"test.csv\""))
                .andExpect(content().bytes(fakeFileContent));

        // then
        Mockito.verify(exportService).downloadReport(uuid);
    }

}
