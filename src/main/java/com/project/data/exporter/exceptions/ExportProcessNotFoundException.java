package com.project.data.exporter.exceptions;


import java.io.Serial;

public class ExportProcessNotFoundException extends GlobalException {

    @Serial
    private static final long serialVersionUID = -3738165734486282086L;

    public ExportProcessNotFoundException(String message) {
        super(message);
    }

    @Override
    public String getErrorCode() {
        return ErrorCodes.EXPORT_PROCESS_NOT_FOUND_ERROR;
    }
}
