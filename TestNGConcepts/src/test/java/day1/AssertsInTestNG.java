package day1;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class AssertsInTestNG {
	
	
	@Test(enabled = false)
	public void loginWithValidCredentials() 
	{
		System.out.println("User name entered as Bala");
		System.out.println("Password Enetred as Test@123");
		System.out.println("Login button clicked");
		String actualTitle = "Google";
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
	
	@Test
	public void loginWithValidCredentials_softAssert() 
	{
		
		SoftAssert sa = new SoftAssert(); // Softassert obj
		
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
			sa.fail();
		}
		
		System.out.println("end of testcases..");
		
		sa.assertAll();
	}

}
