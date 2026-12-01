Tool: Claude Opus 5.5
Date: 2026-12-02
Prompt: docs/ai/backlog-prompt.txt

# Product backlog draft: CDTI library loans

Stories marked **[NOT IN INTENT]** go beyond what the intent asks for. Criteria marked **[NOT IN INTENT]** are extra conditions inside a story that is in scope.

## Story 1: Link my LINE account to my student ID

As a student
So that the library can send my loan reminders to LINE
I want to link my LINE account to my student ID

Acceptance criteria
- Happy path: Given I am a student with student ID 6810301028, when I add the library LINE account and enter my student ID, then I see "Your LINE is linked to 6810301028".
- Sad path: Given I enter a student ID that the library does not know, when I submit it, then I see "Student ID not found" and nothing is linked.
- Sad path: Given my student ID is already linked to another LINE account, when I try to link it, then I see "This student ID is already linked" and the old link stays.

## Story 2: Get a LINE reminder before the due date

As a student
So that I give back my books on time and do not pay a fine
I want to get a reminder on LINE before a book is due

Acceptance criteria
- Happy path: Given I borrowed "Clean Code" and it is due on 2026-12-10, when it is 3 days before the due date, then I get a LINE message with the book title and the due date.
- Sad path: Given I have not linked my LINE account, when the reminder time comes, then no LINE message is sent and the loan is not changed.
- Sad path: Given I returned the book before the reminder time, when the reminder time comes, then no reminder is sent for that book.

## Story 3: See my loans and due dates on my phone

As a student
So that I know which books I must give back and when
I want to see all my current loans with their due dates on my phone

Acceptance criteria
- Happy path: Given I have 2 books on loan, when I open "My loans", then I see both titles and their due dates, the earliest due date first.
- Sad path: Given I have no books on loan, when I open "My loans", then I see "You have no books on loan".

## Story 4: Renew a loan on my phone

As a student
So that I can keep a book longer without going to the counter
I want to renew a loan from my phone

Acceptance criteria
- Happy path: Given "Clean Code" is due on 2026-12-10 and I have not renewed it, when I tap "Renew", then the new due date is shown and I get a LINE message with the new due date.
- Sad path: Given I already renewed "Clean Code" 2 times, when I tap "Renew", then I see "You cannot renew this book again" and the due date does not change.
- Sad path: Given another student has reserved "Clean Code", when I tap "Renew", then I see "This book is reserved by another student" and the due date does not change.
- Sad path: Given the book is already overdue, when I tap "Renew", then I see "Overdue books must be returned at the counter". **[NOT IN INTENT]**

## Story 5: See if a book is on the shelf

As a student
So that I do not walk to the shelf for a book that is not there
I want to see on my phone if a book is on the shelf right now

Acceptance criteria
- Happy path: Given "Database Systems" has 1 copy that is on the shelf, when I search for "Database Systems", then I see "On the shelf" and the shelf number.
- Sad path: Given all copies of "Database Systems" are on loan, when I search for it, then I see "On loan" and the earliest due date.
- Sad path: Given no book matches my search, when I search for "Datbase", then I see "No books found".

## Story 6: Librarian marks a book as missing from the shelf

As a librarian
So that students do not see "On the shelf" for a book that is not there
I want to mark a copy as missing when I cannot find it on the shelf

Acceptance criteria
- Happy path: Given the system says copy 2 of "Database Systems" is on the shelf, when I mark copy 2 as missing, then students see "Not available" for that copy.
- Sad path: Given the copy is on loan, when I try to mark it as missing, then I see "This copy is on loan" and nothing changes.

## Story 7: Reserve a book that is on loan

As a student
So that I get a book that another student has now
I want to reserve a book that is on loan

Acceptance criteria
- Happy path: Given all copies of "Clean Code" are on loan, when I tap "Reserve", then I see my place in the queue, for example "You are number 2".
- Sad path: Given a copy of "Clean Code" is on the shelf, when I try to reserve it, then I see "This book is on the shelf, you can borrow it now".
- Sad path: Given I already reserved "Clean Code", when I tap "Reserve" again, then I see "You already reserved this book".

Note: the intent only names reservations in an open question; it does not ask for a reservation feature. **[NOT IN INTENT]**

## Story 8: Get a LINE message when my reserved book comes back

As a student
So that I can pick up my reserved book in time
I want to get a LINE message when the book I reserved is returned

Acceptance criteria
- Happy path: Given I am first in the queue for "Clean Code", when another student returns it, then I get a LINE message that says the book is held for me until a pickup date.
- Sad path: Given I do not pick up the book by the pickup date, when the date passes, then the next student in the queue gets the message. **[NOT IN INTENT]**

**[NOT IN INTENT]**

## Story 9: Librarian sees the list of overdue loans

As a librarian
So that I can follow up on books that are late
I want to see a list of overdue loans with the student ID and the due date

Acceptance criteria
- Happy path: Given 3 loans are past their due date, when I open "Overdue loans", then I see 3 rows with the student ID, the title and the due date, the oldest first.
- Sad path: Given no loans are overdue, when I open "Overdue loans", then I see "No overdue loans".

**[NOT IN INTENT]**

## Story 10: Librarian sets the reminder and renewal rules

As a librarian
So that the system follows the library rules
I want to set how many days before the due date the reminder comes and how many times a book can be renewed

Acceptance criteria
- Happy path: Given the reminder is set to 3 days, when I change it to 2 days and save, then the next reminders come 2 days before the due date.
- Sad path: Given I enter 0 or a negative number, when I save, then I see "Enter a number of 1 or more" and the old rule stays.

**[NOT IN INTENT]**

## Assumptions not in the intent

1. The reminder comes 3 days before the due date (open question in the intent).
2. A student can renew a book 2 times (open question in the intent).
3. A reserved book is held for 2 days after it is returned (open question in the intent).
4. A reserved book cannot be renewed by the student who has it.
5. Overdue books cannot be renewed on the phone.
6. The library system can tell us, in real time, whether a copy is on loan or on the shelf.
7. Each book has a shelf number that the system knows.
8. Students sign in on the phone with their student ID only.

## Areas of concern

1. Shelf status can be wrong even when the loan data is right, for example when a book is put back on the wrong shelf or read inside the library. Story 6 only helps when a librarian notices.
2. Linking LINE to a student ID must not let one student see another student's loans. The intent does not say how a student proves the student ID is theirs.
3. The intent says the system does not keep reading history. A list of past loans or past reservations could count as reading history; the team should ask the customer proxy where the line is.
4. LINE messages may fail or be blocked by the student. The intent does not say whether the library needs another reminder channel.
5. The counter, the kiosk and the website already exist. The backlog does not say how the new phone features get data from them.
