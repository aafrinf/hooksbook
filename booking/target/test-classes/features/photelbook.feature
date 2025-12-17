Feature: Hotel Booking
  @regression
  Scenario: Verify user can search and book a hotel
    Given User is on the Hotels page
    When User enters hotel location as "Dubai"
    And User selects check in date "20-11-2025"
    And User selects check out date "25-11-2025"
    And User selects number of adults "2"
    And User selects number of rooms "1"
    And User clicks on Search Hotels button
    When User selects the first hotel from the list
    And User clicks Book Now button
    And User enters booking details
    And User confirms the booking
    Then Booking should be successful