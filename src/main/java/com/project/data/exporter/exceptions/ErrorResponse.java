package com.project.data.exporter.exceptions;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ErrorResponse implements Serializable {
    @Serial
    private static final long serialVersionUID = -8459515801040955655L;

    private final String serviceName = "data-exporter";

    private final String code;
    private final String message;
}
