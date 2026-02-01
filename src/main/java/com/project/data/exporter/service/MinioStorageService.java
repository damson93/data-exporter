package com.project.data.exporter.service;

import com.project.data.exporter.db_model.FileFormat;
import com.project.data.exporter.exceptions.CreateBucketException;
import com.project.data.exporter.minio.MinioStorageClient;
import io.minio.GetObjectResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;

@Slf4j
@Service
@RequiredArgsConstructor
public class MinioStorageService {

    @Value("${app.minio.bucketName}")
    private String bucketName;

    @Value("${app.minio.staticMediaUrl}")
    private String staticMediaUrl;

    private final MinioStorageClient minioClient;

    public String saveFileToMinio(File file, String fileName, FileFormat fileFormat) {
        checkBucketExists();
        log.info("Saving file to Minio: {} with format: {}", fileName, fileFormat);
        minioClient.putFileWithContentToBucket(file, fileName, bucketName, fileFormat.getContentType());
        return buildUrl(fileName);
    }

    public GetObjectResponse downloadFileFromMinio(String fileName) {
        return minioClient.downloadFile(bucketName, fileName);
    }

    public void deleteFileFromMinio(String fileName) {
        minioClient.deleteFile(bucketName, fileName);
    }

    private void checkBucketExists() {
        if (!minioClient.checkBucketExists(bucketName)) {
            log.info("Create a new bucket for export csv: {}", bucketName);
            createBucket();
        }
    }

    private void createBucket() {
        if (!minioClient.createBucketWithResult(bucketName)) {
            throw new CreateBucketException();
        }
    }

    private String buildUrl(String fileName) {
        return staticMediaUrl + "/" + bucketName + "/" + fileName;
    }

}
