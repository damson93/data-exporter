package com.project.data.exporter.exceptions;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ErrorCodes {

    private static final String APP_PREFIX = "exporter-";

    public static final String EXCEEDED_XLSX_ROW_LIMIT_ERROR = APP_PREFIX + "001";
    public static final String QUERY_EXECUTOR_ERROR = APP_PREFIX + "002";
    public static final String EXPORT_PROCESS_NOT_FOUND_ERROR = APP_PREFIX + "003";
    public static final String FILE_DOWNLOAD_ERROR = APP_PREFIX + "004";
    public static final String LIST_OBJECT_ERROR = APP_PREFIX + "005";
    public static final String MINIO_CREATE_BUCKET_ERROR = APP_PREFIX + "006";
    public static final String DOWNLOAD_OBJECT_ERROR = APP_PREFIX + "007";
    public static final String REMOVE_OBJECT_ERROR = APP_PREFIX + "008";
    public static final String UPLOAD_OBJECT_ERROR = APP_PREFIX + "009";

}
