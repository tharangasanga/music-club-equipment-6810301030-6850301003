Feature: View Music Club Equipment Catalog (US-01)
  As a music club member
  I want to view all club equipment with its current status and borrowing details
  So that I immediately know what is available and where borrowed items are

  Scenario: View equipment list showing available, borrowed, and under-repair items
    Given the current time is "2026-12-18 10:00"
    And the club catalog has the following equipment:
      | id     | name             |
      | EQ-001 | Acoustic Guitar  |
      | EQ-002 | Dynamic Mic      |
      | EQ-003 | Guitar Amplifier |
    And "Japan" has borrowed "EQ-002" to use at "Practice Room 2" until "2026-12-18 18:00"
    And "EQ-003" is marked under repair for "Broken power switch"
    When a member views the equipment catalog
    Then the catalog displays 3 equipment items
    And equipment "EQ-001" is shown with status "Available"
    And equipment "EQ-002" is shown with status "Borrowed" by "Japan" at "Practice Room 2" due "2026-12-18 18:00"
    And equipment "EQ-003" is shown with status "Under Repair"

  Scenario: View an empty equipment catalog
    Given the club catalog has no equipment
    When a member views the equipment catalog
    Then the catalog displays 0 equipment items
    And the member sees the message "No equipment items in the catalog"
