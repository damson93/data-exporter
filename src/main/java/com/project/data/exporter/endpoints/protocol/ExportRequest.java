package com.project.data.exporter.endpoints.protocol;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.data.exporter.db_model.FileFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for triggering a new data export process")
public class ExportRequest {

    @Schema(description = "The name of the generated report file", example = "customers_report")
    @NotNull
    private String reportName;

    @Schema(description = "The target file format for the export", example = "CSV")
    @NotNull
    private FileFormat fileFormat;

    @Schema(description = "Database field name to sort the results by", example = "creation_date")
    private String sortBy;

    @Schema(description = "The direction of sorting", example = "desc", allowableValues = {"asc", "desc"})
    @Pattern(regexp = "asc|desc")
    private String sortDirection = "asc";

    @Schema(description = "List of specific fields to include in the export. Leave empty for all fields.", example = "[\"first_name\", \"last_name\", \"email\"]")
    private List<String> projection = new ArrayList<>();

    @Schema(description = "The language for column headers and localized content", example = "EN")
    private Language language;

    @JsonIgnore
    public boolean shouldValidateXlsxRowLimit() {
        return fileFormat == FileFormat.XLSX;
    }
}
