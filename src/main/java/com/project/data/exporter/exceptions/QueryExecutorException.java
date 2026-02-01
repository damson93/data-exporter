package com.project.data.exporter.exceptions;

import java.io.Serial;

public class QueryExecutorException extends GlobalException {

    @Serial
    private static final long serialVersionUID = 3501267741579077104L;

    public QueryExecutorException(String message) {
        super(message);
    }

    @Override
    public String getErrorCode() {
        return ErrorCodes.QUERY_EXECUTOR_ERROR;
    }
}
