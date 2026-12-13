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

    // Runs once, when the class is first used: reads db.properties and loads the MySQL driver
    static {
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