package com.project.data.exporter.provider;

import com.project.data.exporter.endpoints.protocol.ExportRequest;
import com.project.data.exporter.endpoints.protocol.ExportSource;

import java.util.List;
import java.util.Map;

public interface ExportDataProvider {
    ExportSource getSource();

    List<Map<String, Object>> fetchData(ExportRequest request, int page, int pageSize);
    
    long countData();
}