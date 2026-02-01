package com.project.data.exporter.dto;

import java.util.List;
import java.util.Map;

public record HeaderTranslation(List<String> columnKeys, Map<String, String> translationMap) {

    public String[] translatedHeaders() {
        return columnKeys.stream()
                .map(k -> translationMap.getOrDefault(k, k))
                .toArray(String[]::new);
    }
}
