package steps;

import io.cucumber.java.en.*;

public class DataDrivenSteps {

	
	@Given("I want create user with name {string}")
	public void i_want_create_user_with_name(String userName) {
		
		System.out.println("User Created with name as "+ userName);
	    
	}

	@When("My age is  {int}")
	public void my_age_is(Integer age) {
	    
		System.out.println("user age is stored as "+ age);
	}

	@Then("I verify the {string}")
	public void i_verify_the(String status) {
		
		System.out.println("User creation status "+ status);
	    
	}
}
