package com.example.library;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DbUtil {
    private static String url;
    private static String user;
    private static String password;

    public static void init(String propsPath) throws IOException {
        if (url != null) return; // already loaded
        Properties p = new Properties();
        try (InputStream in = DbUtil.class.getResourceAsStream(propsPath)) {
            if (in == null) {
                throw new IOException("Could not load " + propsPath + " from classpath");
            }
            p.load(in);
        }
        url = p.getProperty("db.url");
        user = p.getProperty("db.user");
        password = p.getProperty("db.password");
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new IOException("PostgreSQL JDBC driver not found. Add it to Tomcat lib or WAR.", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
}
