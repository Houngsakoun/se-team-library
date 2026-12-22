Feature: LINE reminder before the due date
  As a student
  So that I give back my books on time and do not pay a fine
  I want to get a reminder on LINE 3 days and 1 day before a book is due, and on the day it becomes overdue

  Scenario: Happy path - 3 days before the due date
    Given the student "Big" has linked LINE
    And the book "How to be like NAMO" is due on "2026-12-30"
    When today is "2026-12-27"
    Then a LINE reminder should be sent

  Scenario: Happy path - 1 day before the due date
    Given the student "Big" has linked LINE
    And the book "How to be like NAMO" is due on "2026-12-30"
    When today is "2026-12-29"
    Then a LINE reminder should be sent

  Scenario: Happy path - the day the book becomes overdue
    Given the student "Big" has linked LINE
    And the book "How to be like NAMO" is due on "2026-12-30"
    When today is "2026-12-31"
    Then a LINE reminder should be sent

  Scenario: Sad path - LINE is not linked
    Given the student "Big" has not linked LINE
    And the book "How to be like NAMO" is due on "2026-12-30"
    When today is "2026-12-27"
    Then no LINE reminder should be sent