package com.project.data.exporter.exceptions;


import java.io.Serial;

public class ExceededXlsxRowLimitException extends GlobalException {

    @Serial
    private static final long serialVersionUID = -272320727197762284L;

    public ExceededXlsxRowLimitException() {
        super("The query result exceeds the XLSX row limit of 1,048,576 rows.");
    }

    @Override
    public String getErrorCode() {
        return ErrorCodes.EXCEEDED_XLSX_ROW_LIMIT_ERROR;
    }
}
