package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HookStep {
	@Given("testing given criteria")
	public void testing_given_criteria() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("given");
	}
	@When("testing when criteria")
	public void testing_when_criteria() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("when");
	}
	@Then("testing then criteria")
	public void testing_then_criteria() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("then");
	}


}
