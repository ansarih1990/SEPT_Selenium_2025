package day1a;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class TestNGBaseClass {
	
	
	@Parameters({"URL"})
	@BeforeSuite
	public void beforeSuite(String appUrl) 
	{
		System.out.println("get start Time");
		System.out.println(appUrl);
	}
	
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("get end time");
		System.out.println("execution time =  end - start");
	}
	
	
	@Parameters({"Browser"})
	@BeforeTest
	public void beforeTest(String bName) 
	{
		System.out.println("@BeforeTest exeucted on ::" +bName);
	}
	
	@AfterTest
	public void afterTest() 
	{
		System.out.println("@AfterTest executed");
	}
	
	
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

}
