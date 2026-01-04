package com.redbus.pages;

import com.redbus.core.DriverFactory;
import com.redbus.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BusDetailsPage {
    private final WebDriver driver;
    private final By seatLayout = By.cssSelector(".seat-layout");
    private final By closeSeatLayout = By.cssSelector(".close-seat");

    public BusDetailsPage() { this.driver = DriverFactory.getDriver(); }

    public boolean isSeatLayoutVisible() {
        return ElementUtils.isVisible(seatLayout);
    }

    public void closeSeatLayout() {
        ElementUtils.click(closeSeatLayout);
    }
}