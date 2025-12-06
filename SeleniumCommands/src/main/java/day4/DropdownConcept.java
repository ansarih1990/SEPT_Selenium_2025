package day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import common.SeleniumGenerics;

public class DropdownConcept extends SeleniumGenerics {


	public void selectData() {


		WebElement dayEle = driver.findElement(By.id("day"));

		Select st = new Select(dayEle); // Comes from Selenium lib (Support.UI package)

		String defaultSelectedOption =	st.getFirstSelectedOption().getText();
		System.out.println(defaultSelectedOption);
		
		//st.selectByIndex(29);      //3
		//st.selectByValue("15");   //1
		st.selectByVisibleText("10");  //2
		//st.selectByContainsVisibleText("He:"); //4
		
		
		System.out.println(st.getFirstSelectedOption().getText());
	}

	public static void main(String[] args) {

		DropdownConcept obj = new DropdownConcept();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/validate");
		obj.selectData();
	}



}
