Feature: Search buses
  As a traveler
  I want to search buses by source, destination, and date
  So I can view available options

  @sanity @positive
  Scenario Outline: Valid search should return results
    Given I am on the Red Bus home page
    When I search buses from "<source>" to "<destination>" on "<date>"
    Then I should see available buses

    Examples:
      | source | destination | date       |
      | Salem  | Chennai     | 20-01-2026 |
      | Coimbatore | Bangalore | 21-01-2026 |

  @negative
  Scenario Outline: Invalid search shows no results
    Given I am on the Red Bus home page
    When I search buses from "<source>" to "<destination>" on "<date>"
    Then I should see no buses message

    Examples:
      | source | destination | date       |
      | XYZ    | PQR         | 20-01-2026 |
      | Salem  | Salem       | 20-01-2026 |