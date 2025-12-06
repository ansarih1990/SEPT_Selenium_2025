package day9;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class JavaScriptExecutorExample {

	public WebDriver driver =null;

	public void openBrowser() 
	{
		driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		//driver.get("https://www.flipkart.com/clothing-and-accessories/topwear/tshirt/men-tshirt/pr?sid=clo%2Cash%2Cank%2Cedy&otracker=categorytree&otracker=nmenu_sub_Men_0_T-Shirts&page=1");
		driver.get("https://playground.bsparksoftwaretechnologies.com/send_keys");
	}
	public void ScrollToElementAndHighlight() throws InterruptedException 
	{
		WebElement next = driver.findElement(By.xpath("//span[text()='Next']"));

		//scroll to element
		JavascriptExecutor js = (JavascriptExecutor)driver;

		js.executeScript("arguments[0].scrollIntoView(true);", next);

		//to highlight 
		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 5px solid red;');", next);

		System.out.println(next.getText());


		Thread.sleep(5000);
		// For clicking the element using JS
		js.executeScript("arguments[0].click();", next);
		//next.click();

	}

	public void setAttribute() 
	{
		WebElement ele = driver.findElement(By.id("disabled"));
		//ele.sendKeys("djhfw"); // it wont work on disabled element
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value', 'BSPARK')", ele);
	}

	public static void main(String[] args) throws InterruptedException {

		JavaScriptExecutorExample obj = new JavaScriptExecutorExample();
		obj.openBrowser();
		//obj.ScrollToElementAndHighlight();
		obj.setAttribute();
	}

	// Sendkeys in JS
	//Webelement inputField = driver.findElement(By.id('gbqfq'));
	//js.executeScript("arguments[0].setAttribute('value', 'Balamurugan')", inputField);

}


























