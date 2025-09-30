package utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();

    static {
        loadProperties();
    }

    private static void loadProperties() {
        try (InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                System.out.println("Uyarı: config.properties dosyası bulunamadı! Varsayılan değerler kullanılacak.");
                return;
            }
            properties.load(input);
        } catch (IOException e) {
            System.out.println("config.properties dosyası okunurken hata: " + e.getMessage());
        }
    }

    public static String getProperty(String key, String defaultValue) {
        String value = properties.getProperty(key);
        return (value == null || value.trim().isEmpty()) ? defaultValue : value.trim();
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    // Yeni metod: property değerinin olup olmadığını kontrol etmek için
    public static boolean hasProperty(String key) {
        return properties.containsKey(key) && properties.getProperty(key) != null
                && !properties.getProperty(key).trim().isEmpty();
    }
}