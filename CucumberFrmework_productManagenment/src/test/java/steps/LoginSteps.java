package steps;

import io.cucumber.java.en.*;

public class LoginSteps {

	
	@Given("user click Product Managnement link")
	public void user_click_product_managnement_link() {
	    Hooks._DashboardPage.clickProductManagement();
	}

	@Then("Validate Login functionlity With inValid data as {string} and {string} and {string}")
	public void validate_login_functionlity_with_in_valid_data_as_and_and(String userName, String pwd, String errormsg) {
	    
		Hooks._LoginPage.loginWithInValidData(userName, pwd, errormsg);
	}

	@Then("I Logout")
	public void logout() 
	{
		System.out.println("Iam logout");
	}
}
