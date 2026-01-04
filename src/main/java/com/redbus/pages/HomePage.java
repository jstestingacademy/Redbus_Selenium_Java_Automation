package com.redbus.pages;

import com.redbus.core.DriverFactory;
import com.redbus.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final WebDriver driver;
    private final By sourceInput = By.id("src");
    private final By destinationInput = By.id("dest");
    private final By datePicker = By.id("onward_cal");
    private final By searchBtn = By.id("search_btn");

    public HomePage() {
        this.driver = DriverFactory.getDriver();
    }

    public HomePage enterSource(String source) {
        ElementUtils.type(sourceInput, source);
        ElementUtils.selectFirstAutocomplete(sourceInput);
        return this;
    }

    public HomePage enterDestination(String destination) {
        ElementUtils.type(destinationInput, destination);
        ElementUtils.selectFirstAutocomplete(destinationInput);
        return this;
    }

    public HomePage selectOnwardDate(String ddMMyyyy) {
        ElementUtils.setDate(datePicker, ddMMyyyy);
        return this;
    }

    public void clickSearch() {
        ElementUtils.click(searchBtn);
    }
}