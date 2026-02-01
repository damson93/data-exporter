package com.project.data.exporter.endpoints.protocol;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Language {
    PL("pl_PL"),
    EN("en_EN");

    private final String code;
}
