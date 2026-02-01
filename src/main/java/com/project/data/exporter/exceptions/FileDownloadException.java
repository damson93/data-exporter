package com.project.data.exporter.exceptions;


import java.io.Serial;
import java.text.MessageFormat;

public class FileDownloadException extends GlobalException {

    @Serial
    private static final long serialVersionUID = 6795402580724493955L;

    public FileDownloadException(String fileName) {
        super(MessageFormat.format("Could not download file: {0}", fileName));
    }

    @Override
    public String getErrorCode() {
        return ErrorCodes.FILE_DOWNLOAD_ERROR;
    }
}
