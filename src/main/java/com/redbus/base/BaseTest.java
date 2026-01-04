package com.redbus.base;

import com.redbus.core.ConfigManager;
import com.redbus.core.DriverFactory;
import com.redbus.core.ExtentManager;
import com.redbus.enums.BrowserType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;

public abstract class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        BrowserType browser = ConfigManager.getBrowser();
        DriverFactory.initDriver(browser, ConfigManager.isHeadless());
        driver = DriverFactory.getDriver();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(ConfigManager.getPageLoadTimeout()));
        wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigManager.getExplicitWait()));
        driver.get(ConfigManager.getBaseUrl());
        ExtentManager.startTest(this.getClass().getSimpleName());
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        ExtentManager.endTest();
        DriverFactory.quitDriver();
    }
}