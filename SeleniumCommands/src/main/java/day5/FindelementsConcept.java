package day5;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import common.SeleniumGenerics;

public class FindelementsConcept extends SeleniumGenerics {
	
	
	public void learnLinkText() 
	{
		WebElement homePageLinkEle = driver.findElement(By.partialLinkText("HOME"));
		String text = homePageLinkEle.getText();
		System.out.println(text);
		homePageLinkEle.click();
	}
	
	public void getAllLinksFromGivenPage() 
	{
	 //List<WebElement> allLinkEle =	driver.findElements(By.tagName("a"));
	 List<WebElement> allLinkEle =	driver.findElements(By.className("Navigation_link__OJL0o"));
	 System.out.println(allLinkEle.size());
	 
	 
	 for (WebElement linkele : allLinkEle) {
		
		 System.err.println(linkele.getText());
	}
	 
	}
	public static void main(String[] args) {
		
		FindelementsConcept obj = new FindelementsConcept();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/navigation");
		//obj.learnLinkText();
		obj.getAllLinksFromGivenPage();
		
	}

}
