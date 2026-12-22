package th.ac.cdti.rottenpotatoes.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** One book title and its copies. */
public class Book {
  private final String title;
  private final int copies;
  private final List<LocalDate> dueDates = new ArrayList<>();

  /** Creates a book. */
  public Book(String title, int copies) {
    this.title = title;
    this.copies = copies;
  }

  public String getTitle() {
    return title;
  }

  public void lend(LocalDate dueDate) {
    dueDates.add(dueDate);
  }

  /** Tells if a copy is on the shelf. */
  public String status() {
    if (dueDates.size() < copies) {
      return "On the shelf";
    } else {
      return "On loan";
    }
  }

  public LocalDate earliestDueDate() {
    return Collections.min(dueDates);
  }
}