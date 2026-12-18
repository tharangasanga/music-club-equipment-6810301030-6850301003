package th.ac.musicclub;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SmokeSteps {
    private boolean initialized;
    private boolean executed;

    @Given("the project test suite is initialized")
    public void theProjectTestSuiteIsInitialized() {
        initialized = true;
    }

    @When("Cucumber executes this scenario")
    public void cucumberExecutesThisScenario() {
        executed = initialized;
    }

    @Then("it should pass successfully")
    public void itShouldPassSuccessfully() {
        assertTrue(executed);
    }
}
