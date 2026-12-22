package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/** A student who borrows books. */
public class Student {
  private final String name;
  private final boolean lineLinked;

  /** Creates a student. */
  public Student(String name, boolean lineLinked) {
    this.name = name;
    this.lineLinked = lineLinked;
  }

  public String getName() {
    return name;
  }

  /** Tells if a LINE reminder must be sent today. */
  public boolean needsReminder(LocalDate dueDate, LocalDate today) {
    if (!lineLinked) {
      return false;
    }
    long daysLeft = ChronoUnit.DAYS.between(today, dueDate);
    return daysLeft == 3 || daysLeft == 1 || daysLeft == -1;
  }
}