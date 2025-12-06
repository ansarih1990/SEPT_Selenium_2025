package day1;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnatationSequence {

	@BeforeClass
	public void beforeClass() 
	{
		System.out.println("Read data from excel sheet");
	}
	
	@AfterClass
	public void afterClass() 
	{
		System.out.println("Close Excel Sheet");
	}
	
	@BeforeMethod // runs before each @Test
	public void openBrowser() 
	{
		System.out.println("Chrome browser is opened");
	}
	
	@AfterMethod // runs after each @Test
	public void closeBrowser() 
	{
		System.out.println("Chrome browser is closed");
	}

	@Test()
	public void loginWithValidCredentials() 
	{		
		System.out.println("User name entered as Bala");
		System.out.println("Password Enetred as Test@123");
		System.out.println("Login button clicked");
		String actualTitle = "Microsoft";
		if(actualTitle.equals("Microsoft"))
		{
			System.out.println("Passed");
		}else 
		{
			System.err.println("Failed");
			Assert.fail(); // hard assert 
		}
		
		System.out.println("end of testcases..");
	}
	
	
	@Test()
	public void loginWithInvalidValidCredentials() 
	{
		System.out.println("User name entered as Bala");
		System.out.println("Password Enetred as Test@123");
		System.out.println("Login button clicked");
		String actualTitle = "Google";
		if(actualTitle.equals("Google"))
		{
			System.out.println("Passed");
		}else 
		{
			System.err.println("Failed");
			Assert.fail(); // hard assert 
		}
		
		System.out.println("end of testcases..");
	}
}
