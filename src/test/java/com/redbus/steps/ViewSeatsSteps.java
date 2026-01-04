package com.redbus.steps;

import com.redbus.pages.BusDetailsPage;
import com.redbus.pages.HomePage;
import com.redbus.pages.SearchResultPage;

import io.cucumber.java.en.*;
import org.testng.Assert;

public class ViewSeatsSteps {

    private final HomePage home = new HomePage();
    private final SearchResultPage results = new SearchResultPage();
    private final BusDetailsPage busDetails = new BusDetailsPage();

    @Given("I have searched for buses from {string} to {string} on {string}")
    public void i_have_searched(String source, String destination, String date) {
        home.enterSource(source)
            .enterDestination(destination)
            .selectOnwardDate(date)
            .clickSearch();
    }

    @When("I open seat view for the first bus")
    public void i_open_seat_view_for_first_bus() {
        results.viewSeatsOnFirstBus();
    }

    @Then("seat layout should be visible")
    public void seat_layout_should_be_visible() {
        Assert.assertTrue(busDetails.isSeatLayoutVisible(), "Seat layout is not visible");
    }

    @Then("I should be informed that no buses are available")
    public void informed_no_buses() {
        Assert.assertTrue(results.hasNoResultsError(), "No buses indicator missing");
    }
}