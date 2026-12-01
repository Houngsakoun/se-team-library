@'
# Intent: borrow and return CDTI library books without missing due dates
Author: PatinyaNarathong and Houngsakoun, for the customer proxy (library staff and students who use the library). Status: draft.

## Problem
A student who borrows books from the CDTI library often cannot find the book on the shelf,
even when the website says it is available.
The student also forgets to give back the book on the due date and pays a fine,
because there is no reminder, and renewing a loan is hard.

## Proposed outcome
The student gets a reminder on LINE before the due date.
On the phone, the student can renew the book and see if a book is on the shelf.

## Affected users and systems
Students first, then librarians. LINE sends the reminders.
The library already has a counter, a self-service kiosk and a website that shows book status.

## Constraints
The system does not keep the ID card number, the address or the reading history.
It uses only the student ID.

## Open questions
How long is a reserved book held for the student after it is returned?
How many days before the due date should the reminder come?
How many times can a student renew a book?
'@ | Set-Content -Path docs\intent\product.md -Encoding utf8