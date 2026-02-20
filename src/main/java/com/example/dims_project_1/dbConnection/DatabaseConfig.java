package com.example.dims_project_1.dbConnection;

import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class DatabaseConfig {
    private final static Properties properties = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream("config.properties")) {
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Could not find config.properties file!");
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}