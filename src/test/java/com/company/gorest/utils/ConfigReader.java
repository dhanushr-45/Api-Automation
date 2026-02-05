package com.company.gorest.utils;

import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();

    static {
        try {
            InputStream is = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");
            properties.load(is);
        } catch (Exception e) {
            throw new RuntimeException("Unable to load config.properties");
        }
    }

    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value != null && value.contains("${")) {
            String envKey = value.replace("${", "").replace("}", "");
            return System.getenv(envKey);
        }
        return value;
    }
}
