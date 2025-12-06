package steps;

import io.cucumber.java.en.*;

public class LoginSteps {

	
	@Given("User open chrome browser")
	public void user_open_chrome_browser() {
	    
		System.out.println("Chrome browser is opened...");
	}

	@When("User enter username and password")
	public void user_enter_username_and_password() {
	   
		System.out.println("Username is admin and password is Test@123 entered");
	}

	@When("User click login button")
	public void user_click_login_button() {
		System.out.println("User clicked login button");
	}

	@Then("user validate home page title")
	public void user_validate_home_page_title() {
		System.out.println("Home page title is bspark");
	}

	@Then("user close browser")
	public void user_close_browser() {
		System.out.println("Chrome browser closed");
	}
	
	@Then("user validate error messages")
	public void validateErrorMessage() {
		
		System.out.println("Error message matched");
	   
	}
	
	
	@When("User enter username as {string} and password as {string}")
	public void user_enter_username_as_and_password_as(String userName, String pwd)
	{
	  System.out.println("Username entered is "+ userName);
	  System.out.println("Password entered is  "+ pwd);
	}

	@Then("user validate home page title {string}")
	public void user_validate_home_page_title(String expectedTitle) {
	    
		if(expectedTitle.equals("Bala"))
		{
			System.out.println("Title Matched");
		}else 
		{
			System.out.println("Title not matched");
		}
	}

}
