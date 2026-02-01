package com.project.data.exporter.endpoints;

import com.project.data.exporter.AbstractIntegrationTest;
import com.project.data.exporter.service.RemovalProcessor;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.times;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class ExportedDataRemovalControllerTest extends AbstractIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RemovalProcessor removalProcessor;

    @Test
    void shouldInvokeProcessRemovingFiles() throws Exception {
        mockMvc.perform(delete("/api/v1/export/cleanup")
                        .header("X-TenantId", "test-tenant"))
                .andExpect(status().isOk());

        Mockito.verify(removalProcessor, times(1)).processRemovingFiles();
    }

}
