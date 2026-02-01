package com.project.data.exporter.db_model;

import lombok.AccessLevel;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = ExportProcess.TABLE_NAME)
@EqualsAndHashCode(callSuper = true, onlyExplicitlyIncluded = true)
public class ExportProcess extends BaseEntity {

    static final String TABLE_NAME = "export_process";
    private static final String EXPORT_PROCESS_SEQUENCE = "export_process_seq";

    @Id
    @NotNull
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = EXPORT_PROCESS_SEQUENCE)
    @SequenceGenerator(name = EXPORT_PROCESS_SEQUENCE, sequenceName = EXPORT_PROCESS_SEQUENCE, allocationSize = 50, initialValue = 1)
    @Setter(AccessLevel.NONE)
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    private ExportProcessStatus status;

    private String fileName;

    private String fileUrl;

    @NotNull
    @Enumerated(EnumType.STRING)
    private FileFormat fileFormat;

    public static ExportProcess start(FileFormat fileFormat) {
        final var process = new ExportProcess();
        process.status = ExportProcessStatus.IN_PROGRESS;
        process.fileFormat = fileFormat;
        return process;
    }

    public void markAsDone(String fName, String fUrl) {
        this.status = ExportProcessStatus.DONE;
        this.fileName = fName;
        this.fileUrl = fUrl;
    }

    public void markAsFailed() {
        this.status = ExportProcessStatus.FAILED;
    }
}
