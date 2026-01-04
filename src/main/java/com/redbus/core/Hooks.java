package com.redbus.core;



import com.redbus.core.DriverFactory;
import com.redbus.core.ConfigManager;
import com.redbus.core.ExtentManager;
import io.cucumber.java.*;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @Before
    public void beforeScenario(Scenario scenario) {
        // Initialize driver once per scenario
        DriverFactory.initDriver(ConfigManager.getBrowser(), ConfigManager.isHeadless());
        DriverFactory.getDriver().get(ConfigManager.getBaseUrl());

        // Start Extent test node
        ExtentManager.startTest(scenario.getName());
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        // Log step result in Extent
        if (scenario.isFailed()) {
            ExtentManager.getTest().fail("Step failed");
        } else {
            ExtentManager.getTest().info("Step passed");
        }
    }

    @After
    public void afterScenario(Scenario scenario) {
        // Attach screenshot only if driver is alive
        if (scenario.isFailed() && ConfigManager.isScreenshotOnFail() && DriverFactory.getDriver() != null) {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }

        // End Extent test and quit driver
        ExtentManager.endTest();
        DriverFactory.quitDriver();
    }
}
