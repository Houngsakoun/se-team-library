package th.ac.cdti.rottenpotatoes.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.LocalDate;
import th.ac.cdti.rottenpotatoes.domain.Student;

/** Steps for the LINE reminder feature. */
public class ReminderSteps {
  private Student student;
  private LocalDate dueDate;
  private boolean sent;

  @Given("the student {string} has linked LINE")
  public void linked(String name) {
    student = new Student(name, true);
  }

  @Given("the student {string} has not linked LINE")
  public void notLinked(String name) {
    student = new Student(name, false);
  }

  @Given("the book {string} is due on {string}")
  public void bookIsDue(String title, String date) {
    dueDate = LocalDate.parse(date);
  }

  @When("today is {string}")
  public void todayIs(String date) {
    sent = student.needsReminder(dueDate, LocalDate.parse(date));
  }

  @Then("a LINE reminder should be sent")
  public void reminderSent() {
    assertThat(sent).isTrue();
  }

  @Then("no LINE reminder should be sent")
  public void reminderNotSent() {
    assertThat(sent).isFalse();
  }
}