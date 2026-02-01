package com.project.data.exporter.repository;

import com.project.data.exporter.db_model.ExportProcess;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExportProcessRepository extends JpaRepository<ExportProcess, Long> {

    Optional<ExportProcess> findByUuid(String uuid);

    List<ExportProcess> findByCreationDateIsBefore(OffsetDateTime creationDateBefore);

}
