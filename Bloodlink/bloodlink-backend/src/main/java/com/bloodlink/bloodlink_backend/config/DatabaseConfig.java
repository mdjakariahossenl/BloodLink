package com.bloodlink.bloodlink_backend.config;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DatabaseConfig {

    private static final String DEFAULT_DB_URL = "jdbc:postgresql://localhost:5432/bloodlink";
    private static final DatabaseSettings SETTINGS = loadSettings();

    private DatabaseConfig() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
                SETTINGS.url(),
                SETTINGS.username(),
                SETTINGS.password()
        );
    }

    private static DatabaseSettings loadSettings() {
        String url = firstNonBlank(
                System.getenv("SPRING_DATASOURCE_URL"),
                System.getenv("DATABASE_URL")
        );
        String username = firstNonBlank(
                System.getenv("SPRING_DATASOURCE_USERNAME"),
                System.getenv("DB_USER")
        );
        String password = firstNonBlank(
                System.getenv("SPRING_DATASOURCE_PASSWORD"),
                System.getenv("DB_PASSWORD")
        );

        if (url == null) {
            url = DEFAULT_DB_URL;
        }

        if (url.startsWith("postgres://") || url.startsWith("postgresql://")) {
            URI databaseUri = URI.create(url);
            if (databaseUri.getHost() == null
                    || databaseUri.getRawPath() == null
                    || databaseUri.getRawPath().length() <= 1) {
                throw new IllegalArgumentException("DATABASE_URL must include a PostgreSQL host and database name");
            }

            String userInfo = databaseUri.getRawUserInfo();
            if (userInfo != null) {
                String[] credentials = userInfo.split(":", 2);
                if (username == null) {
                    username = decode(credentials[0]);
                }
                if (password == null && credentials.length == 2) {
                    password = decode(credentials[1]);
                }
            }

            String port = databaseUri.getPort() < 0 ? "" : ":" + databaseUri.getPort();
            url = "jdbc:postgresql://" + databaseUri.getHost() + port
                    + databaseUri.getRawPath();
            if (databaseUri.getRawQuery() != null) {
                url += "?" + databaseUri.getRawQuery();
            }
        }

        if (!url.startsWith("jdbc:postgresql://")) {
            throw new IllegalArgumentException("Database URL must use PostgreSQL");
        }

        return new DatabaseSettings(
                url,
                username == null ? "postgres" : username,
                password == null ? "" : password
        );
    }

    private static String firstNonBlank(String first, String second) {
        if (first != null && !first.isBlank()) {
            return first;
        }
        return second == null || second.isBlank() ? null : second;
    }

    private static String decode(String value) {
        return URLDecoder.decode(value.replace("+", "%2B"), StandardCharsets.UTF_8);
    }

    private record DatabaseSettings(String url, String username, String password) {}
}