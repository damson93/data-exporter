package com.project.data.exporter.exceptions;

import java.io.Serial;

public class ListObjectException extends GlobalException {

    @Serial
    private static final long serialVersionUID = 306194345299036L;

    public ListObjectException() {
        super("Problem with listing objects in bucket");
    }

    @Override
    public String getErrorCode() {
        return ErrorCodes.LIST_OBJECT_ERROR;
    }
}