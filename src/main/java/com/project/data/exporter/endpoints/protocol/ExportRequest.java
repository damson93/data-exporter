package com.project.data.exporter.endpoints.protocol;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.data.exporter.db_model.FileFormat;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.List;

@Data
public class ExportRequest {

    @NotNull
    private String reportName;

    @NotNull
    private FileFormat fileFormat;

    private String sortBy;

    @Pattern(regexp = "asc|desc")
    private String sortDirection = "asc";

    private List<String> projection;

    private Language language;

    @JsonIgnore
    public boolean shouldValidateXlsxRowLimit() {
        return fileFormat == FileFormat.XLSX;
    }
}
