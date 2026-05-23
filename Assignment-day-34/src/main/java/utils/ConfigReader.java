package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    // Method untuk mengambil properties
    private static Properties properties;

    static {
        try {
            properties = new Properties();
            // Catatan: Tulisan 'name:' di IntelliJ adalah hint otomatis, tidak perlu diketik.
            FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    // Bagian ini terpotong di layarmu, saya tambahkan agar BaseTest.java bisa memanggilnya
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}