package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OutlineStep {
	@Given("I want to write a step with {string}")
	public void i_want_to_write_a_step_with(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("given:"+string);
	}
	@When("i check for the {int} in step")
	public void i_check_for_the_in_step(Integer int1) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("when:"+int1);
	}
	@Then("I verify the {string} in step")
	public void i_verify_the_in_step(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("then:"+string);
	}


}
