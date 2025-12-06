package day2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {

	WebDriver driver = null;
	

	public void openBrowser() 
	{

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://playground.bsparksoftwaretechnologies.com/send_keys");
	}
	
	public void enterText() 
	{
	  WebElement textEle =	driver.findElement(By.id("email"));
	  textEle.sendKeys("Bala@bspark.com");
	  textEle.clear();
	  textEle.sendKeys("John@bspark.com");
	  
	  WebElement textbox2 = driver.findElement(By.name("bst_press"));
	  textbox2.sendKeys("Software");
	  
	  WebElement textbox3 = driver.findElement(By.id("default_text"));
	 String actualData = textbox3.getAttribute("value");
	 System.out.println(actualData);
	}
	
	public static void main(String[] args)  {
		
		WebElementConcept obj = new WebElementConcept();
		obj.openBrowser();
		obj.enterText();
	}
	
}
