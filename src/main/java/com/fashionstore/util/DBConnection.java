package com.fashionstore.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    private static String url;
    private static String user;
    private static String password;

    // Use hosting environment variables when supplied; otherwise keep the local Eclipse setup.
    static {
        try {
            String hostedUrl = System.getenv("DB_URL");
            if (hostedUrl != null && !hostedUrl.isBlank()) {
                url = hostedUrl;
                user = requireEnv("DB_USER");
                password = requireEnv("DB_PASSWORD");
            } else {
                loadLocalConfig();
            }
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (IOException | ClassNotFoundException e) {
            throw new IllegalStateException("Could not set up the database connection", e);
        }
    }

    private static String requireEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(name + " must be configured when using DB_URL");
        }
        return value;
    }

    private static void loadLocalConfig() throws IOException {
        try (InputStream in = DBConnection.class.getResourceAsStream("/db.properties")) {
            if (in == null) {
                throw new RuntimeException(
                        "db.properties not found. Copy db.properties.example to db.properties "
                        + "(in src/main/resources) and enter your MySQL details.");
            }

            Properties props = new Properties();
            props.load(in);
            url = props.getProperty("db.url");
            user = props.getProperty("db.user");
            password = props.getProperty("db.password");

            Class.forName("com.mysql.cj.jdbc.Driver");

        } catch (IOException | ClassNotFoundException e) {
            throw new RuntimeException("Could not set up the database connection", e);
        }
    }

    // Every DAO calls this to get a connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
