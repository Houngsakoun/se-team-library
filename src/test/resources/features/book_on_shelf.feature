Feature: See if a book is on the shelf
  As a student
  So that I do not walk to the shelf for a book that is not there
  I want to see on my phone if a book is on the shelf right now

  Scenario: Happy path - one copy is on loan but others are on the shelf
    Given the library has 100 copies of "How to be like NAMO"
    And a copy of "How to be like NAMO" is on loan until "2026-12-30"
    When I check the book "How to be like NAMO"
    Then I should see the status "On the shelf"

  Scenario: Sad path - all copies are on loan
    Given the library has 1 copies of "How to be like NAMO"
    And a copy of "How to be like NAMO" is on loan until "2026-12-30"
    When I check the book "How to be like NAMO"
    Then I should see the status "On loan"
    And the earliest due date should be "2026-12-30"