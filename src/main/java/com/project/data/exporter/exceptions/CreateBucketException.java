package com.project.data.exporter.exceptions;


import java.io.Serial;

public class CreateBucketException extends GlobalException {

    @Serial
    private static final long serialVersionUID = 157893005474558537L;

    public CreateBucketException() {
        super("Problem with creating bucket");
    }

    @Override
    public String getErrorCode() {
        return ErrorCodes.MINIO_CREATE_BUCKET_ERROR;
    }
}
