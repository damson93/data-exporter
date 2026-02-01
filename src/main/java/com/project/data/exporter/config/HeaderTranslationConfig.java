package com.project.data.exporter.config;


import com.project.data.exporter.dto.HeaderTranslation;
import com.project.data.exporter.endpoints.protocol.ExportSource;
import com.project.data.exporter.endpoints.protocol.Language;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "app.export.header-translation")
public class HeaderTranslationConfig {

    private Map<String, Map<Language, String>> customers = new LinkedHashMap<>();
    private Map<String, Map<Language, String>> orders = new LinkedHashMap<>();

    public HeaderTranslation resolve(ExportSource exportSource, Language language) {
        Map<String, Map<Language, String>> sourceMap = resolveMap(exportSource);

        return new HeaderTranslation(
                new ArrayList<>(sourceMap.keySet()),
                sourceMap.entrySet().stream()
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                e -> e.getValue().getOrDefault(language, e.getKey()),
                                (existing, replacement) -> existing,
                                LinkedHashMap::new
                        ))
        );
    }

    private Map<String, Map<Language, String>> resolveMap(ExportSource exportSource) {
        return switch (exportSource) {
            case CUSTOMERS -> customers;
            case ORDERS -> orders;
        };
    }
}
