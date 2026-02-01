package com.project.data.exporter.exceptions;

import java.io.Serial;

public class UploadObjectException extends GlobalException {

    @Serial
    private static final long serialVersionUID = -4536529793030603662L;

    public UploadObjectException() {
        super("Problem with uploading object");
    }

    @Override
    public String getErrorCode() {
        return ErrorCodes.UPLOAD_OBJECT_ERROR;
    }
}
