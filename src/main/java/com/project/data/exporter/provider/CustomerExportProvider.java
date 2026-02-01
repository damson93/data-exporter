package com.project.data.exporter.provider;

import com.project.data.exporter.config.HeaderTranslationConfig;
import com.project.data.exporter.endpoints.protocol.ExportSource;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

@Getter
@Service
@RequiredArgsConstructor
class CustomerExportProvider extends AbstractExportProvider {
    private final NamedParameterJdbcTemplate jdbcTemplate;
    private final HeaderTranslationConfig translationConfig;

    @Override
    public ExportSource getSource() {
        return ExportSource.CUSTOMERS;
    }
}