package day6;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import common.SeleniumGenerics;

public class HandleFrames extends SeleniumGenerics
{

	public void fillForm() 
	{
		
		//driver.switchTo().frame(0);
		//driver.switchTo().frame("bst_frame1"); // ID or Name
		
		WebElement frameEle =driver.findElement(By.xpath("(//iframe[contains(@class,'Frames_iframe__')])[1]"));
		
		driver.switchTo().frame(frameEle);
		
		WebElement input = driver.findElement(By.xpath("//input[@placeholder='Type your name here']"));
		input.sendKeys("Ansari");
		
		driver.switchTo().defaultContent();
		
		
		WebElement textLink = driver.findElement(By.xpath("//span[text()='TEXT']"));
		textLink.click();
	}
	
	public static void main(String[] args) {
		
		HandleFrames obj = new HandleFrames();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/frames");
		obj.fillForm();
	}
}
