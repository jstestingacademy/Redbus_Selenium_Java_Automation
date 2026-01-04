package com.redbus.steps;

import com.redbus.pages.HomePage;
import com.redbus.pages.SearchResultPage;

import com.redbus.pages.BusDetailsPage;
import com.redbus.pages.SeatSelectionPage;
import com.redbus.core.DriverFactory;
import com.redbus.core.ConfigManager;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class SearchBusSteps {

    private final HomePage home = new HomePage();
    private final SearchResultPage results = new SearchResultPage();

    @Given("I am on the Red Bus home page")
    public void i_am_on_home_page() {
        DriverFactory.getDriver().get(ConfigManager.getBaseUrl());
    }

    @When("I search buses from {string} to {string} on {string}")
    public void i_search_buses(String source, String destination, String date) {
        home.enterSource(source)
            .enterDestination(destination)
            .selectOnwardDate(date)
            .clickSearch();
    }

    @Then("I should see available buses")
    public void i_should_see_available_buses() {
        Assert.assertTrue(results.hasResults(), "Expected bus results to be visible");
    }

    @Then("I should see no buses message")
    public void i_should_see_no_buses_message() {
        Assert.assertTrue(results.hasNoResultsError(), "Expected 'no buses available' message");
    }
}