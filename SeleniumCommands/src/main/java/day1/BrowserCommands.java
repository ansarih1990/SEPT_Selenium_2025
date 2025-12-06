package day1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class BrowserCommands {


	//Interface --> Abstract Method and Static Constants
	
	//Interface obj = new classname()
	
	public void openBrowser() throws InterruptedException
	{

		WebDriver driver = new EdgeDriver();  // opens browser
		
		driver.manage().window().maximize();
		//driver.manage().window().minimize();
		
		//driver.manage().window().fullscreen();
		
		driver.get("https://bsparksoftwaretechnologies.com/");
		
		Thread.sleep(2000);
		
		driver.navigate().back();
		
		Thread.sleep(2000);
		
		driver.navigate().forward();
		
		Thread.sleep(2000);
		
		driver.navigate().refresh();
		
		String actualTitle =driver.getTitle();
		System.out.println(actualTitle);
		
		String actualURL = driver.getCurrentUrl();
		System.out.println(actualURL);
		
		//driver.close();
		
		driver.quit();

	}

	public static void main(String[] args) throws InterruptedException {
		
		BrowserCommands obj = new BrowserCommands();
		obj.openBrowser();
	}
}
