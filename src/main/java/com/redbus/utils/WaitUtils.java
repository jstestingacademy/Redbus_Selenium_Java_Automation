package com.redbus.utils;

import com.redbus.core.DriverFactory;
import com.redbus.core.ConfigManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Utility class for common explicit wait operations.
 * Keeps waits consistent across the framework.
 */
public class WaitUtils {

    private static WebDriver driver() {
        return DriverFactory.getDriver();
    }

    private static WebDriverWait getWait() {
        return new WebDriverWait(driver(), Duration.ofSeconds(ConfigManager.getExplicitWait()));
    }

    // Wait until element is visible
    public static WebElement waitForVisibility(By locator) {
        return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Wait until element is clickable
    public static WebElement waitForClickable(By locator) {
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    // Wait until element is present in DOM
    public static WebElement waitForPresence(By locator) {
        return getWait().until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Wait until text is present in element
    public static boolean waitForText(By locator, String text) {
        return getWait().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    // Wait until element disappears
    public static boolean waitForInvisibility(By locator) {
        return getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    // Wait until page title contains text
    public static boolean waitForTitleContains(String titleFragment) {
        return getWait().until(ExpectedConditions.titleContains(titleFragment));
    }

    // Wait until alert is present
    public static Alert waitForAlert() {
        return getWait().until(ExpectedConditions.alertIsPresent());
    }

    // Custom sleep (use sparingly)
    public static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}