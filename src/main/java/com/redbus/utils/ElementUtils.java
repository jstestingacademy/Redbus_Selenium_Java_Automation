package com.redbus.utils;

import com.redbus.core.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtils {

    private static WebDriver driver() {
        return DriverFactory.getDriver();
    }

    public static void click(By locator) {
        WaitUtils.waitForClickable(locator).click();
    }

    public static void type(By locator, String text) {
        WebElement el = WaitUtils.waitForVisibility(locator);
        el.clear();
        el.sendKeys(text);
    }

    public static boolean isVisible(By locator) {
        try {
            return WaitUtils.waitForVisibility(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public static int count(By locator) {
        return driver().findElements(locator).size();
    }

    public static void selectFirstAutocomplete(By inputLocator) {
        WebElement el = WaitUtils.waitForVisibility(inputLocator);
        el.sendKeys(Keys.ARROW_DOWN);
        el.sendKeys(Keys.ENTER);
    }

    public static void setDate(By dateLocator, String ddMMyyyy) {
        WebElement el = WaitUtils.waitForClickable(dateLocator);
        el.click();
        el.sendKeys(Keys.CONTROL + "a");
        el.sendKeys(ddMMyyyy);
        el.sendKeys(Keys.ENTER);
    }
}