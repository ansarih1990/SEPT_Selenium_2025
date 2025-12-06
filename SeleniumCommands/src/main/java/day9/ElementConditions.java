package day9;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;

import common.SeleniumGenerics;

public class ElementConditions extends SeleniumGenerics {


	public void verifyIfElementIsEnabled() 
	{
		WebElement inputBoxEle = driver.findElement(By.id("disabled"));

		if(inputBoxEle.isEnabled())
		{
			inputBoxEle.sendKeys("Bala");
		}else 
		{
			System.out.println("Element is disabled");
		}
	}
	
	
	public void verifyIfElementIsSelected() 
	{
		
		driver.navigate().to("https://playground.bsparksoftwaretechnologies.com/checkbox");
		WebElement checkboxBoxEle = driver.findElement(By.id("bst_check7"));

		if(checkboxBoxEle.isSelected())
		{
			System.out.println("Element is already selected");
		}else 
		{
			checkboxBoxEle.click();
		}
	}
	
	
	public void verifyIfElementIsDisplayed() 
	{
		
		
		driver.navigate().to("https://playground.bsparksoftwaretechnologies.com/checkbox");
		
		try {
		WebElement checkboxBoxEle = driver.findElement(By.id("bst_check7_bala"));

		if(checkboxBoxEle.isDisplayed())
		{
			checkboxBoxEle.click();
		}
		}catch(NoSuchElementException e)
		{
			System.out.println("Element not displayed in the page");
		}

		
		
	}
	
	public static void main(String[] args) {
		
		ElementConditions obj = new ElementConditions();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/send_keys");
		//obj.verifyIfElementIsEnabled();
		//obj.verifyIfElementIsSelected();
		
		obj.verifyIfElementIsDisplayed();
	}
}
