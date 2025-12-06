package day5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import common.SeleniumGenerics;

public class GetDropdownOptions extends SeleniumGenerics {


	public void getAllOptionFromPage() 
	{
		//driver.findElements(By.tagName("option"));
//		List<WebElement> allOptions = driver.findElements(By.xpath("//select[@id='month']/option"));
//		for (WebElement ele : allOptions) 
//		{
//			System.out.println(ele.getText());
//		}
		
		WebElement monthEle = driver.findElement(By.id("month"));
		Select st = new Select(monthEle);
		st.selectByIndex(9);
		
		List<WebElement> alloption = st.getOptions();
		for (WebElement ele : alloption) {
			
			System.out.println(ele.getText());
		}
	}
	
	public static void main(String[] args) {
		
		GetDropdownOptions obj = new GetDropdownOptions();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/validate");
		obj.getAllOptionFromPage();
	}

}
