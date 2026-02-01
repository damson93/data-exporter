package com.project.data.exporter.db_model;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Getter
@ToString
@MappedSuperclass
@EntityListeners({AuditingEntityListener.class})
public abstract class BaseEntity implements Serializable {

    private static final long serialVersionUID = 1323463338219593928L;
    private static final String SYSTEM = "System";

    @NotNull
    @Column(unique = true)
    private String uuid = UUID.randomUUID().toString();

    @Setter
    @Size(max = 100)
    @Column(name = "created_by")
    private String createdBy = SYSTEM;

    @Setter
    @Size(max = 100)
    @Column(name = "modified_by")
    private String modifiedBy;

    @Setter
    @NotNull
    @CreatedDate
    @Column(name = "creation_date")
    private LocalDateTime creationDate = LocalDateTime.now();

    @Setter
    @LastModifiedDate
    @Column(name = "modification_date")
    private LocalDateTime modificationDate;

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        BaseEntity that = (BaseEntity) o;
        return Objects.equals(uuid, that.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }
}
