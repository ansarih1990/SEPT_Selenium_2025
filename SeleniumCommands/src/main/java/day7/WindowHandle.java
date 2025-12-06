package day7;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import common.SeleniumGenerics;

public class WindowHandle extends SeleniumGenerics
{

	public void switchToChildWindow() 
	{
		String parentWindowSessionID = driver.getWindowHandle();
		System.out.println("Parent window session id is "+ parentWindowSessionID);

		WebElement homepageEle = driver.findElement(By.xpath("//div[contains(@class, 'WindowHandle_buttonGroup')]/button[2]"));
		homepageEle.click();

		Set<String> allWindowSessionID =	driver.getWindowHandles();
		System.out.println(allWindowSessionID);
		
		for (String winSessionID : allWindowSessionID) //2
		{
			if(!winSessionID.equals(parentWindowSessionID))
			{
				driver.switchTo().window(winSessionID);
				if(driver.getCurrentUrl().contains("manual"))
				{
					break;
				}
			}
		}
		
		System.out.println(driver.getCurrentUrl());
		
		//driver.close(); // close will close the current browser where the driver.
		System.out.println("Driver value is "+driver);
		
		//switch back to parent 
		
		driver.switchTo().window(parentWindowSessionID);
		
		System.out.println(driver.getCurrentUrl());
		
		//driver.quit(); // will kill the entire webdriver session which means it closes all the browser opened by webdriver and make driver to null
		
		System.out.println("Driver value is "+driver);
		
		
		
	}

	public static void main(String[] args) {
		WindowHandle obj = new WindowHandle();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/windowhandle");
		obj.switchToChildWindow();
	}

}
