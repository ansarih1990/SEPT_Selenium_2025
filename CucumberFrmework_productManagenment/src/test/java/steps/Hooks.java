package steps;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import common.SeleniumGenerics;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import pages.DashboardPage;
import pages.LoginPage;

public class Hooks extends SeleniumGenerics {

	public WebDriver driver = null;
	public static LoginPage _LoginPage = null;
	public static DashboardPage _DashboardPage =null;
	
	@Before
	public void beforeMethod() 
	{
		driver = openBrowser("chrome", "https://playground.bsparksoftwaretechnologies.com/");
		_LoginPage = PageFactory.initElements(driver, LoginPage.class);
		_DashboardPage = PageFactory.initElements(driver, DashboardPage.class);
	}
	
	@After
	public void afterMethod() 
	{
		closeBrowser(driver);
	}
}
