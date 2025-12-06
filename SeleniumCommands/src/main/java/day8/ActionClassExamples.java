package day8;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import common.SeleniumGenerics;

public class ActionClassExamples extends SeleniumGenerics {
	
	
	public void moveToGivenElement()
	{
		WebElement ele = driver.findElement(By.xpath("//div[text()='ACTION CLASS OPTIONS']"));
		Actions act = new Actions(driver);
		act.moveToElement(ele).perform();
		WebElement framesLink = driver.findElement(By.linkText("Frames"));
		act.moveToElement(framesLink).click().build().perform();
		
	}
	
	public void doubleClickElement() 
	{
		WebElement ele = driver.findElement(By.id("bst_btn"));
		//act.moveToElement(ele).doubleClick().build().perform();
		Actions act = new Actions(driver);
		act.doubleClick(ele).perform();	
	}
	
	public void dragAndDropElement() 
	{
		//act.dragAndDrop(src, target).perform();
	}
	
	public void rightClick() throws Exception 
	{
		WebElement linkEle = driver.findElement(By.linkText("Right Click"));
		Actions act = new Actions(driver);
		act.moveToElement(linkEle).contextClick().build().perform();
		
		Robot rt = new Robot();
		rt.keyPress(KeyEvent.VK_DOWN);
		rt.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		
		rt.keyPress(KeyEvent.VK_DOWN);
		rt.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		
		rt.keyPress(KeyEvent.VK_DOWN);
		rt.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		
		rt.keyPress(KeyEvent.VK_DOWN);
		rt.keyRelease(KeyEvent.VK_DOWN);
		Thread.sleep(2000);
		
		rt.keyPress(KeyEvent.VK_ENTER);
		rt.keyRelease(KeyEvent.VK_ENTER);
	}
	
	public static void main(String[] args) throws Exception {
		ActionClassExamples obj = new ActionClassExamples();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/actionclass");
		//obj.moveToGivenElement();
		//obj.doubleClickElement();
		obj.rightClick();
	}

}
















