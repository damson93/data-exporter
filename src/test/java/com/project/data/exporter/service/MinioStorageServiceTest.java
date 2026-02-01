package com.project.data.exporter.service;

import com.project.data.exporter.db_model.FileFormat;
import com.project.data.exporter.exceptions.CreateBucketException;
import com.project.data.exporter.minio.MinioStorageClient;
import io.minio.GetObjectResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MinioStorageServiceTest {

    private static final String BUCKET_NAME = "test-bucket";

    @Mock
    private MinioStorageClient minioClient;

    @InjectMocks
    private MinioStorageService minioStorageService;

    @BeforeEach
    void setup() {
        ReflectionTestUtils.setField(minioStorageService, "bucketName", BUCKET_NAME);
        ReflectionTestUtils.setField(minioStorageService, "staticMediaUrl", "https://test.minio");
    }

    @Test
    void shouldSaveFileWhenBucketExists() {
        //given
        final var file = mock(File.class);
        final var fileName = "file.csv";

        when(minioClient.checkBucketExists(BUCKET_NAME)).thenReturn(true);

        //when
        final var url = minioStorageService.saveFileToMinio(file, fileName, FileFormat.CSV);

        //then
        verify(minioClient).putFileWithContentToBucket(file, fileName, BUCKET_NAME, FileFormat.CSV.getContentType());
        assertEquals("https://test.minio/test-bucket/file.csv", url);
    }

    @Test
    void shouldCreateBucketWhenBucketDoesNotExist() {
        //given
        final var file = mock(File.class);
        final var fileName = "file.csv";

        when(minioClient.checkBucketExists(BUCKET_NAME)).thenReturn(false);
        when(minioClient.createBucketWithResult(BUCKET_NAME)).thenReturn(true);

        //when
        minioStorageService.saveFileToMinio(file, fileName, FileFormat.CSV);

        //then
        verify(minioClient).createBucketWithResult(BUCKET_NAME);
        verify(minioClient).putFileWithContentToBucket(file, fileName, BUCKET_NAME, FileFormat.CSV.getContentType());
    }

    @Test
    void shouldThrowExceptionWhenCreateBucketFails() {
        //given
        when(minioClient.checkBucketExists(BUCKET_NAME)).thenReturn(false);
        when(minioClient.createBucketWithResult(BUCKET_NAME)).thenReturn(false);

        final var file = mock(File.class);
        final var fileName = "file.csv";

        //when + then
        assertThrows(CreateBucketException.class, () ->
                minioStorageService.saveFileToMinio(file, fileName, FileFormat.CSV));
    }

    @Test
    void shouldDownloadFileFromMinio() {
        //given
        final var fileName = "file.csv";
        final var response = mock(GetObjectResponse.class);

        when(minioClient.downloadFile(BUCKET_NAME, fileName)).thenReturn(response);

        //when
        final var result = minioStorageService.downloadFileFromMinio(fileName);

        //then
        verify(minioClient).downloadFile(BUCKET_NAME, fileName);
        assertEquals(response, result);
    }

    @Test
    void shouldDeleteFileFromMinio() {
        //given
        final var fileName = "file.csv";

        //when
        minioStorageService.deleteFileFromMinio(fileName);

        //then
        verify(minioClient).deleteFile(BUCKET_NAME, fileName);
    }
}
