package com.project.data.exporter.endpoints.protocol;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ExportSource {
    CUSTOMERS("customers"),
    ORDERS("orders");

    private final String tableName;
}
