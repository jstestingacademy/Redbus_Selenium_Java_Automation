package com.redbus.steps;

import com.redbus.pages.SeatSelectionPage;

import com.redbus.pages.HomePage;
import com.redbus.pages.SearchResultPage;
import com.redbus.pages.BusDetailsPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class SelectSeatsSteps {

    private final HomePage home = new HomePage();
    private final SearchResultPage results = new SearchResultPage();
    private final BusDetailsPage busDetails = new BusDetailsPage();
    private final SeatSelectionPage seatSelection = new SeatSelectionPage();

    @Given("I have opened seat view for the first bus")
    public void opened_seat_view_first_bus() {
        results.viewSeatsOnFirstBus();
        Assert.assertTrue(busDetails.isSeatLayoutVisible(), "Seat layout must be visible");
    }

    @When("I select an available seat")
    public void select_available_seat() {
        seatSelection.selectFirstAvailableSeat();
    }

    @Then("selected seat count should be {string}")
    public void selected_seat_count_should_be(String count) {
        Assert.assertEquals(seatSelection.getSelectedSeatCount(), Integer.parseInt(count), "Seat count mismatch");
    }

    @And("I proceed to the next step")
    public void i_proceed_to_next_step() {
        seatSelection.proceed();
        // Add assertion for navigation / validation message if needed
    }

    @When("I try to proceed without seat selection")
    public void proceed_without_selection() {
        seatSelection.proceed();
    }

    @Then("I should see validation preventing continuation")
    public void check_validation_preventing() {
        // Example: verify same page or error toast visible
        Assert.assertTrue(seatSelection.getSelectedSeatCount() == 0, "No seat should be selected");
        // Add: Assert for toast/error locator if present
    }
}