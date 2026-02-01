package com.project.data.exporter.minio;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "app.minio")
class MinioResourceConfig {

    private String endpointUrl;
    private String accessKey;
    private String secretKey;
    private String region;
    private String staticMediaUrl;

}