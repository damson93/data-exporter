package com.project.data.exporter.exceptions;


import java.io.Serial;

public class RemoveObjectException extends GlobalException {

    @Serial
    private static final long serialVersionUID = 306194345299036L;

    public RemoveObjectException() {
        super("Problem with removing objects in bucket");
    }

    @Override
    public String getErrorCode() {
        return String.valueOf(ErrorCodes.REMOVE_OBJECT_ERROR);
    }
}
