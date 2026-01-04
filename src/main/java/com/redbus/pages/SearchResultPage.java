package com.redbus.pages;

import com.redbus.core.DriverFactory;
import com.redbus.utils.ElementUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultPage {
    private final WebDriver driver;
    private final By resultsContainer = By.cssSelector(".bus-items");
    private final By firstBusViewSeatsBtn = By.xpath("(//div[contains(@class,'button view-seats')])[1]");
    private final By filterAC = By.xpath("//label[contains(.,'AC')]");
    private final By errorNoResults = By.cssSelector(".no-bus-found");

    public SearchResultPage() {
        this.driver = DriverFactory.getDriver();
    }

    public boolean hasResults() {
        return ElementUtils.isVisible(resultsContainer);
    }

    public boolean hasNoResultsError() {
        return ElementUtils.isVisible(errorNoResults);
    }

    public SearchResultPage applyACFilter() {
        ElementUtils.click(filterAC);
        return this;
    }

    public void viewSeatsOnFirstBus() {
        ElementUtils.click(firstBusViewSeatsBtn);
    }
}