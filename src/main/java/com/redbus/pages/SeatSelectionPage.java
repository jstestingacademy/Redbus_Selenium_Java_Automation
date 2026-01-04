package com.redbus.pages;

import com.redbus.core.DriverFactory;
import com.redbus.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SeatSelectionPage {
    private final WebDriver driver;
    private final By availableSeats = By.cssSelector(".seat.available");
    private final By selectedSeats = By.cssSelector(".seat.selected");
    private final By proceedBtn = By.cssSelector(".proceed-button");

    public SeatSelectionPage() { this.driver = DriverFactory.getDriver(); }

    public SeatSelectionPage selectFirstAvailableSeat() {
        ElementUtils.click(availableSeats);
        return this;
    }

    public int getSelectedSeatCount() {
        return ElementUtils.count(selectedSeats);
    }

    public void proceed() {
        ElementUtils.click(proceedBtn);
    }
}