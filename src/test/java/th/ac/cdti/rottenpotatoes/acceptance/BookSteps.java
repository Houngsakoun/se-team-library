package th.ac.cdti.rottenpotatoes.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.LocalDate;
import th.ac.cdti.rottenpotatoes.domain.Book;

/** Steps for the shelf feature. */
public class BookSteps {
  private Book book;
  private String status;

  @Given("the library has {int} copies of {string}")
  public void libraryHas(int copies, String title) {
    book = new Book(title, copies);
  }

  @Given("a copy of {string} is on loan until {string}")
  public void onLoanUntil(String title, String dueDate) {
    book.lend(LocalDate.parse(dueDate));
  }

  @When("I check the book {string}")
  public void checkBook(String title) {
    status = book.status();
  }

  @Then("I should see the status {string}")
  public void shouldSeeStatus(String expected) {
    assertThat(status).isEqualTo(expected);
  }

  @Then("the earliest due date should be {string}")
  public void earliestDueDateShouldBe(String expected) {
    assertThat(book.earliestDueDate()).isEqualTo(LocalDate.parse(expected));
  }
}