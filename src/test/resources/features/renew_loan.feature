Feature: Renew a loan
  As a student
  So that I can keep a book longer without going to the counter
  I want to renew a loan from my phone, up to 2 times for each loan

Scenario: Happy path -the due date moves 7 days
  Given "Big" borrowed the book "Game of Thrones" due on "2026-12-30"
  When "Big" renews the book "Game of Thrones"
  Then the due date of "Game of Thrones" should be "2027-01-06"

Scenario: Sad path - already renewed 2 times
  Given "Big" borrowed the book "Game of Thrones" due on "2026-12-30"
  And the loan of "Game of Thrones" was already renewed 2 times
  When "Big" renews the book "Game of Thrones" 
  Then I should see the message "You cannot renew this book again"
  And the due date of "Game of Thrones" should be "2026-12-30"
