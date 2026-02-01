package com.project.data.exporter;

import org.apache.commons.lang3.StringUtils;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

public class PostgresDockerContainer extends PostgreSQLContainer {
    private static final String POSTGRES_VERSION = "postgres:14.6";
    private static final String USERNAME_AND_PASSWORD = "sa";

    public PostgresDockerContainer(String dbName, String schemaName, String initScript) {
        super(DockerImageName.parse(POSTGRES_VERSION).asCompatibleSubstituteFor("postgres"));
        this.withDatabaseName(dbName);
        this.withUsername(USERNAME_AND_PASSWORD);
        this.withPassword(USERNAME_AND_PASSWORD);
        this.withUrlParam("currentSchema", schemaName);
        this.withUrlParam("stringtype", "UNSPECIFIED");
        if (!StringUtils.isEmpty(initScript)) {
            this.withInitScript(initScript);
        }

    }

    @Override
    public void start() {
        super.start();
    }
}