package com.speedtest.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    private static void loadProperties() {
        if (properties == null) {
            properties = new Properties();
            try (FileInputStream fis = new FileInputStream(CONFIG_PATH)) {
                properties.load(fis);
                System.out.println("✅ Configuration loaded");
            } catch (IOException e) {
                throw new RuntimeException("Failed to load config.properties", e);
            }
        }
    }

    public static String getProperty(String key) {
        if (properties == null) loadProperties();
        return properties.getProperty(key, "");
    }

    public static String getProperty(String key, String defaultValue) {
        if (properties == null) loadProperties();
        return properties.getProperty(key, defaultValue);
    }
}