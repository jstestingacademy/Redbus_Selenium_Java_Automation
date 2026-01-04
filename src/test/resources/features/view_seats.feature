Feature: View seats
  As a traveler
  I want to view seats of a selected bus
  So that I can choose my preferred seat

  @regression @positive
  Scenario: View seats for first bus in results
    Given I have searched for buses from "Salem" to "Chennai" on "20-01-2026"
    When I open seat view for the first bus
    Then seat layout should be visible

  @negative
  Scenario: View seats when no buses are available
    Given I have searched for buses from "XYZ" to "PQR" on "20-01-2026"
    When I try to open seat view for the first bus
    Then I should be informed that no buses are available