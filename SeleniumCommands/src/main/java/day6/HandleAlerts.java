package day6;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import common.SeleniumGenerics;

public class HandleAlerts extends SeleniumGenerics
{
	
	public void acceptAlert() throws InterruptedException 
	{
		WebElement ele = driver.findElement(By.xpath("(//button[text()='HIT ME'])[3]"));
		ele.click();
		
		Thread.sleep(2000);
		
		
		Alert at = driver.switchTo().alert();
		 String data = at.getText();
		 System.out.println(data);
		 
		 at.sendKeys("Balamurugan");
		 
		 at.accept();
		 //at.dismiss();
	}
	
	
	public static void main(String[] args) throws InterruptedException {
		
		HandleAlerts obj = new HandleAlerts();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/alert");
		obj.acceptAlert();
	}

}
