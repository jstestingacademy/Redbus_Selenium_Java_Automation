package com.redbus.core;

import com.redbus.enums.BrowserType;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class ConfigManager {
    private static final Properties props = new Properties();

    static {
        try (FileInputStream fis = new FileInputStream("src/test/resources/config/config.properties")) {
            props.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Could not load config.properties", e);
        }
    }

    public static String getBaseUrl() { return props.getProperty("base.url"); }
    public static BrowserType getBrowser() { 
    	return BrowserType.valueOf(props.getProperty("browser").toUpperCase());
    	}
    public static boolean isHeadless() { return Boolean.parseBoolean(props.getProperty("headless")); }
    public static int getExplicitWait() { return Integer.parseInt(props.getProperty("explicit.wait")); }
    public static int getPageLoadTimeout() { return Integer.parseInt(props.getProperty("page.load.timeout")); }
    public static String getReportsDir() { return props.getProperty("reports.dir"); }
    public static boolean isScreenshotOnFail() { return Boolean.parseBoolean(props.getProperty("screenshot.on.fail")); }
}