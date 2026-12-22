package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;

/** One book loan. */
public class Loan {
  private final String borrower;
  private final String title;
  private LocalDate dueDate;
  private int renewals;

  /** Creates a loan. */
  public Loan(String borrower, String title, LocalDate dueDate, int renewals) {
    this.borrower = borrower;
    this.title = title;
    this.dueDate = dueDate;
    this.renewals = renewals;
  }

  public String getBorrower() {
    return borrower;
  }

  public String getTitle() {
    return title;
  }

  public LocalDate getDueDate() {
    return dueDate;
  }

  public int getRenewals() {
    return renewals;
  }

  /** Renew the loan. */
  public void renew() {
    if (renewals >= 2) {
      throw new IllegalStateException("You cannot renew this book again");
    } else {
      renewals++;
      dueDate = dueDate.plusWeeks(1);
    }
  }
}
