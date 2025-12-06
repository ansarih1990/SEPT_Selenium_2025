package day1a;

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends TestNGBaseClass{


	
	@Test
	public void loginWithValidData() 
	{
		System.out.println("Login success");
		Assert.fail();
	}
}
