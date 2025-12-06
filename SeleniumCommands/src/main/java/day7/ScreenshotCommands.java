package day7;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import common.SeleniumGenerics;

public class ScreenshotCommands extends SeleniumGenerics {



	// Step 1 : Download common IO jar - https://mvnrepository.com/artifact/commons-io/commons-io/2.19.0
	// Step 2:  Click Maven
	// Step 3 : Copy dependency and paste in POM.xml file


	public void takeScreenShot(String screeshotName) throws Exception 
	{	
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		// now copy the  screenshot to desired location using copyFile method from common io jar
		FileUtils. copyFile(src, new File("./Screenshot/"+screeshotName+".png"));
	}
	
	public void takeElementScreenshot() throws IOException 
	{
		WebElement ele = driver.findElement(By.id("bst_btn4"));
		
		File src= ele.getScreenshotAs(OutputType.FILE);
		// now copy the  screenshot to desired location using copyFile method from common io jar
		FileUtils.copyFile(src, new File("./Screenshot/elementScreenshot.png"));
	}

	public static void main(String[] args) throws Exception {

		ScreenshotCommands obj = new ScreenshotCommands();
		obj.openBrowser("https://playground.bsparksoftwaretechnologies.com/windowhandle");
		obj.takeScreenShot("windowhandleScreen");
		obj.takeElementScreenshot();
		
		obj.driver.navigate().to("https://www.bsparksoftwaretechnologies.com/");
		obj.takeScreenShot("Bsparkwebsite");
		
	}
}
