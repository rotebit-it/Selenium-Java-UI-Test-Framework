package com.training.selenium.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Day 5: Externalized config + Singleton pattern.
 * Reads config.properties once and resolves env-specific values based on
 * the `env` system property injected by the active Maven profile
 * (see pom.xml <profiles> qa / prod-smoke).
 */
public class ConfigReader {

    private static ConfigReader instance;
    private final Properties properties;
    private final String env;

    private ConfigReader() {
        properties = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties not found on classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
        env = System.getProperty("env", "qa");
    }

    public static synchronized ConfigReader getInstance() {
        if (instance == null) {
            instance = new ConfigReader();
        }
        return instance;
    }

    public String getUrl() {
        return properties.getProperty(env + ".url");
    }

    public String getBrowser() {
        return properties.getProperty(env + ".browser", "chrome");
    }

    public boolean isHeadless() {
        return Boolean.parseBoolean(System.getProperty("headless", "true"));
    }

    public int getImplicitWaitSeconds() {
        return Integer.parseInt(properties.getProperty("implicit.wait.seconds", "5"));
    }

    public int getExplicitWaitSeconds() {
        return Integer.parseInt(properties.getProperty("explicit.wait.seconds", "15"));
    }

    public String getScreenshotDir() {
        return properties.getProperty("screenshot.dir", "test-output/screenshots");
    }
}
