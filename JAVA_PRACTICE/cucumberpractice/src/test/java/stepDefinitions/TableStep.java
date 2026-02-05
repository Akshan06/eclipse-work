package stepDefinitions;

import java.util.Map;
import java.util.Map.Entry;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class TableStep {
	@Given("user is on the sign up  screen")
	public void user_is_on_the_sign_up_screen() {
	    // Write code here that turns the phrase above into concrete actions
	    System.out.println("GIVEN");
	}
	@Then("user enter details")
	public void user_enter_details(DataTable dataTable) {
		Map<String,String>data=dataTable.asMap();
		for(Entry<String, String> e:data.entrySet()) {
			System.out.println(e.getKey()+":"+e.getValue());
		}
	    System.out.println();
	}

}
