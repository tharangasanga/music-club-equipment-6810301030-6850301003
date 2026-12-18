Feature: Return Borrowed Equipment (US-04)
  As a music club member
  I want to return borrowed equipment so its status becomes available again
  So that other members can borrow it and my 1-item quota is restored

  Background:
    Given the current time is "2026-12-18 10:00"
    And the club catalog has the following equipment:
      | id     | name             |
      | EQ-001 | Acoustic Guitar  |
      | EQ-002 | Dynamic Mic      |
      | EQ-003 | Guitar Amplifier |

  Scenario: Successfully return borrowed equipment and restore member quota
    Given "Suvijak" has borrowed "EQ-001" to use at "Practice Room 2" until "2026-12-18 16:00"
    When "EQ-001" is returned
    Then the return succeeds
    And equipment "EQ-001" is shown with status "Available"
    And equipment "EQ-001" has no active borrowing details
    When "Suvijak" borrows "EQ-002" to use at "Practice Room 2" until "2026-12-18 18:00"
    Then the borrowing succeeds

  Scenario: Reject returning equipment that is already available
    When "EQ-001" is returned
    Then the request is rejected with message "Equipment is not currently borrowed"

  Scenario: Reject returning equipment that is under repair
    Given "EQ-003" is marked under repair for "Loose jack"
    When "EQ-003" is returned
    Then the request is rejected with message "Equipment is not currently borrowed"
