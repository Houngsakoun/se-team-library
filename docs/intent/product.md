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
When all copies are on loan, the student can reserve the book and see their place in the queue.

## Affected users and systems
Students first, then librarians. LINE sends the reminders.
The library already has a counter, a self-service kiosk and a website that shows book status.

## Constraints
The system does not keep the ID card number, the address or the reading history.
It uses only the student ID.

## Answers from the customer proxy (CDTI librarian, 2026-12-02)
- The reminder comes 3 days and 1 day before the due date, and again on the day the book is overdue.
- A student can renew a loan up to 2 times. No renewal when another student reserved the book or the student has unpaid fines over the limit.
- An overdue book cannot be renewed on the phone; the student goes to the counter.
- A reserved book is held for 3 working days after the student gets the message. After that, the next student in the queue gets it.

## Open questions
What is the fine limit that stops a student from renewing?
