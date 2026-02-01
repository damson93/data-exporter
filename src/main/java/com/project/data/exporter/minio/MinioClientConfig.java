package com.project.data.exporter.minio;

import io.minio.MinioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
class MinioClientConfig {

    @Bean
    public MinioClient minioClient(MinioResourceConfig minioResourceConfig) {
        return MinioClient.builder()
                .endpoint(minioResourceConfig.getEndpointUrl())
                .credentials(minioResourceConfig.getAccessKey(), minioResourceConfig.getSecretKey())
                .region(minioResourceConfig.getRegion())
                .build();
    }
}
