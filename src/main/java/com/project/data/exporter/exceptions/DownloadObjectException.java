package com.project.data.exporter.exceptions;


import java.io.Serial;

public class DownloadObjectException extends GlobalException {

    @Serial
    private static final long serialVersionUID = 5461969852100618158L;

    public DownloadObjectException() {
        super("Problem with downloading object");
    }

    @Override
    public String getErrorCode() {
        return ErrorCodes.DOWNLOAD_OBJECT_ERROR;
    }
}
