package com.example.automationtestingbasics.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtil {
    private Properties properties;

    public PropertiesUtil(String propertyFilePath) throws IOException {
        properties = new Properties();
        FileInputStream fis = new FileInputStream(propertyFilePath);
        properties.load(fis);
        fis.close();
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
