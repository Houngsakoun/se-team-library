package th.ac.cdti.rottenpotatoes.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.time.LocalDate;
import th.ac.cdti.rottenpotatoes.domain.Loan;

/** Steps for the loan features. */
public class LoanSteps {
  private Loan loan;
  private String message;

  @Given("{string} borrowed the book {string} due on {string}")
  public void borrowed(String borrower, String title, String dueDate) {
    loan = new Loan(borrower, title, LocalDate.parse(dueDate), 0);
  }

  @Given("the loan of {string} was already renewed {int} times")
  public void alreadyRenewed(String title, int times) {
    loan = new Loan(loan.getBorrower(), loan.getTitle(), loan.getDueDate(), times);
  }
  /** Keeps the message when the loan cannot be renewed. */
  @When("{string} renews the book {string}")
  public void renews(String borrower, String title) {
    try {
      loan.renew();
    } catch (IllegalStateException e) {
      message = e.getMessage();
    }
  }

  @Then("the due date of {string} should be {string}")
  public void dueDateShouldBe(String title, String expected) {
    assertThat(loan.getDueDate()).isEqualTo(LocalDate.parse(expected));
  }

  @Then("I should see the message {string}")
  public void shouldSeeMessage(String expected) {
    assertThat(message).isEqualTo(expected);
  }
}
