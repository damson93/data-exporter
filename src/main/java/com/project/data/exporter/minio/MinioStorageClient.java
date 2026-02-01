package com.project.data.exporter.minio;

import com.project.data.exporter.exceptions.DownloadObjectException;
import com.project.data.exporter.exceptions.RemoveObjectException;
import com.project.data.exporter.exceptions.UploadObjectException;
import io.minio.BucketExistsArgs;
import io.minio.GetObjectArgs;
import io.minio.GetObjectResponse;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.RemoveObjectArgs;
import io.minio.SetBucketPolicyArgs;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.io.File;
import java.io.FileInputStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class MinioStorageClient {
    private static final String BUCKET_VALIDATION_MESSAGE = "Bucket name cannot be null";
    private static final String BUCKET_POLICY = "{\"Version\": \"2012-10-17\", \"Statement\": [{\"Effect\": \"Allow\", "
                                                + "\"Principal\": {\"AWS\": [\"*\"]}, \"Action\": [\"s3:GetBucketLocation\", \"s3:ListBucket\"], \"Resource\":"
                                                + " [\"arn:aws:s3:::bucket-name\"]}, {\"Effect\": \"Allow\", \"Principal\": {\"AWS\": [\"*\"]}, \"Action\": "
                                                + "[\"s3:GetObject\"], \"Resource\": [\"arn:aws:s3:::bucket-name/*\"]}]}";

    private final MinioClient minioClient;

    public GetObjectResponse downloadFile(String bucketName, String fileName) {
        log.info("Downloading file: {} from bucket: {}", fileName, bucketName);
        try {
            return minioClient.getObject(GetObjectArgs.builder()
                    .bucket(bucketName)
                    .object(fileName)
                    .build());
        } catch (Exception ex) {
            log.error("Problem with download file", ex);
            throw new DownloadObjectException();
        }
    }

    public boolean createBucketWithResult(String name) {
        Assert.isTrue(!ObjectUtils.isEmpty(name), BUCKET_VALIDATION_MESSAGE);
        try {
            log.info("Creating bucket: {}", name);
            minioClient.makeBucket(MakeBucketArgs.builder().bucket(name).build());
            log.info("Set bucket policy: {}", name);
            minioClient.setBucketPolicy(SetBucketPolicyArgs.builder().bucket(name)
                    .config(BUCKET_POLICY.replace("bucket-name", name)).build());
            return true;
        } catch (Exception ex) {
            log.error("Problem with creating bucket", ex);
            return false;
        }
    }

    public boolean checkBucketExists(String name) {
        Assert.isTrue(!ObjectUtils.isEmpty(name), BUCKET_VALIDATION_MESSAGE);
        try {
            return minioClient.bucketExists(BucketExistsArgs.builder().bucket(name).build());
        } catch (Exception ex) {
            log.error("Problem with deleting bucket", ex);
            return false;
        }
    }

    public void deleteFile(String bucket, String filePath) {
        Assert.isTrue(!ObjectUtils.isEmpty(bucket), BUCKET_VALIDATION_MESSAGE);
        Assert.isTrue(!ObjectUtils.isEmpty(filePath), "FilePath name cannot be null");

        try {
            minioClient.removeObject(RemoveObjectArgs
                    .builder()
                    .bucket(bucket)
                    .object(filePath)
                    .build());
        } catch (Exception ex) {
            log.error("Problem with deleting file", ex);
            throw new RemoveObjectException();
        }
    }

    public void putFileWithContentToBucket(File file, String fileName, String bucket, String contentType) {
        log.info("Putting file: {} to bucket: {}", fileName, bucket);
        try {
            minioClient.putObject(PutObjectArgs.builder()
                    .bucket(bucket)
                    .object(fileName)
                    .stream(new FileInputStream(file), file.length(), -1)
                    .contentType(contentType)
                    .build());
        } catch (Exception ex) {
            log.error("Problem with putting file", ex);
            throw new UploadObjectException();
        }
    }
}