package day3;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;

import common.SeleniumGenerics;

public class FillRegistartionForm extends SeleniumGenerics{

	
	public void clickSignUpButton() 
	{
		WebElement button = driver.findElement(By.id("bst_007"));
		button.click();
		String actualValue = button.getText();
		System.out.println(actualValue);
	}
	
	
	public void navigateToOtherURL() {
		
		driver.navigate().to("https://playground.bsparksoftwaretechnologies.com/radio");
		
		String data = driver.getPageSource();
		System.out.println(data);
		
		Dimension dim = new Dimension(200, 700);
		driver.manage().window().setSize(dim);
		
	}
	
	
	public static void main(String[] args) {
		
		FillRegistartionForm obj = new FillRegistartionForm();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/validate");
		obj.clickSignUpButton();
		obj.navigateToOtherURL();
	}
	
	
}
