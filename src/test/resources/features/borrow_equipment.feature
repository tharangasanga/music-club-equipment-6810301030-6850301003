Feature: Borrow Music Club Equipment and Enforce Quota (US-02, US-03)
  As a music club member
  I want to borrow available equipment with borrower name, location, and return time under a 1-item quota
  So that everyone knows who has each item and equipment is shared fairly

  Background:
    Given the current time is "2026-12-18 10:00"
    And the club catalog has the following equipment:
      | id     | name             |
      | EQ-001 | Acoustic Guitar  |
      | EQ-002 | Dynamic Mic      |
      | EQ-003 | Guitar Amplifier |

  Scenario: Successfully borrow an available piece of equipment
    When "Thara" borrows "EQ-001" to use at "Main Auditorium" until "2026-12-18 17:00"
    Then the borrowing succeeds
    And equipment "EQ-001" is shown with status "Borrowed" by "Thara" at "Main Auditorium" due "2026-12-18 17:00"

  Scenario: Reject borrowing equipment that is already borrowed
    Given "Japan" has borrowed "EQ-001" to use at "Practice Room 1" until "2026-12-18 16:00"
    When "Suvijak" borrows "EQ-001" to use at "Practice Room 2" until "2026-12-18 18:00"
    Then the request is rejected with message "Equipment is already borrowed"

  Scenario: Reject borrowing equipment that is under repair
    Given "EQ-003" is marked under repair for "Distorted speaker"
    When "Thara" borrows "EQ-003" to use at "Practice Room 1" until "2026-12-18 17:00"
    Then the request is rejected with message "Equipment is under repair and cannot be borrowed"

  Scenario: Reject borrowing when usage location is missing
    When "Thara" borrows "EQ-001" to use at "" until "2026-12-18 17:00"
    Then the request is rejected with message "Usage location is required"

  Scenario: Reject borrowing when return time is in the past
    When "Thara" borrows "EQ-001" to use at "Practice Room 1" until "2026-12-18 09:00"
    Then the request is rejected with message "Return time must be in the future"

  Scenario: Reject borrowing a second item when member already holds one item
    Given "Thara" has borrowed "EQ-001" to use at "Practice Room 1" until "2026-12-18 16:00"
    When "Thara" borrows "EQ-002" to use at "Practice Room 1" until "2026-12-18 16:00"
    Then the request is rejected with message "Member has reached the borrowing quota of 1 item"
