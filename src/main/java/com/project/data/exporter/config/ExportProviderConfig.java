package com.project.data.exporter.config;

import com.project.data.exporter.endpoints.protocol.ExportSource;
import com.project.data.exporter.provider.ExportDataProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Configuration
public class ExportProviderConfig {

    @Bean
    public Map<ExportSource, ExportDataProvider> exportProviderMap(List<ExportDataProvider> providers) {
        return providers.stream()
                .collect(Collectors.toMap(ExportDataProvider::getSource, p -> p));
    }
}