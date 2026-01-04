Feature: Select seats
  As a traveler
  I want to select seats and proceed
  So that I can continue with booking

  @regression @positive
  Scenario: Select a seat and proceed
    Given I have searched for buses from "Salem" to "Chennai" on "20-01-2026"
    And I have opened seat view for the first bus
    When I select an available seat
    Then selected seat count should be "1"
    And I proceed to the next step

  @negative
  Scenario: Proceed without selecting any seat
    Given I have searched for buses from "Salem" to "Chennai" on "20-01-2026"
    And I have opened seat view for the first bus
    When I try to proceed without seat selection
    Then I should see validation preventing continuation