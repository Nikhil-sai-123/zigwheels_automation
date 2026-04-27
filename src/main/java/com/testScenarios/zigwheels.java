package com.testScenarios;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

//import com.util.utils;

import Base.Base;
import utils.Highlighter;


public class zigwheels extends Base {

	// Method to open the zigwheels site
	public void OpenUrl() {

		driver.get(prop.getProperty("websiteURLKey"));

	}

	public static void hoverdropdown() throws IOException {

		logger = report.createTest("Displaying the upcoming bikes of Honda under 4 Lac");

		// hover on new bikes (drop down-1)
		//WebElement newbikes = driver.findElement(By.xpath("//a[normalize-space()='New Bikes']"));
		
		//new xpath change for above one
		WebElement newbikes = driver.findElement(By.xpath("//ul[@class='h-d-nav fnt-15 pl-0 txt-c ']/li[3]"));
		
		
        Highlighter.highLightElement(driver, newbikes);
		Actions action = new Actions(driver);
		action.moveToElement(newbikes).build().perform();

		// to click option upcoming bikes after hovering
		//WebElement upBikes=driver.findElement(By.xpath("//span[normalize-space()='Upcoming Bikes']"));
		 
		//new xpath change for above one
		 WebElement upBikes=driver.findElement(By.xpath("//ul[@class='h-d-nav fnt-15 pl-0 txt-c ']/li[3]/ul/li[4]"));
		 
		 
	        Highlighter.highLightElement(driver, upBikes);
		 upBikes.click();
		reportPass("From drop-down Upcoming bikes selected");
	}

	public static void selectoption() throws IOException, InterruptedException {

		// select manufacturerd (dropdown-2)
		/*
		WebElement dropdown = driver.findElement(By.cssSelector("#makeId"));
        Highlighter.highLightElement(driver, dropdown);
		Select select = new Select(dropdown);
		// select Honda
		select.selectByIndex(2);
		reportPass("Honda manufacurer selected");
		*/
		
		//changing above method since due to updates in websites
		//WebElement Option = driver.findElement(By.xpath("//*[@class='ns-icR pl-15 fnt-m']/div/div/div/ul/li[5]"));

		//WebElement HondaOption = driver.findElement(By.xpath("//a[text()='Honda']"));
		//HondaOption.click();
		
		WebElement honda = driver.findElement(By.xpath("//a[contains(text(),'Honda')]"));

		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].scrollIntoView({block:'center'});", honda);

		Thread.sleep(1000); // small pause for UI shift

		((JavascriptExecutor) driver).executeScript(
		    "arguments[0].click();", honda);
	}


	public static void scrollup() {
		// scroll up
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("window.scrollBy(0,-1500)", "");
	}

	public static void scrolldown() {
		
		//scrolling down till Upcoming bikes by Brand text
		WebElement brands = driver.findElement(By.xpath("//*[text()='Upcoming Bikes by Brand']"));
		String brandstxt = brands.getText();
		//scroll down
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		if(brandstxt.equals("Upcoming Bike By Brands")) {
			js1.executeScript("arguments[0].scrollIntoView(true);", brands);
		}
		
		
		//js1.executeScript("window.scrollBy(580, 2791)");
		
		
	}
         
	
	

	public static void capturescreenshot() throws IOException  {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		//driver.findElement(By.xpath("//span[normalize-space()='Next']")).click();

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		TakesScreenshot ts = (TakesScreenshot) driver;
		File file = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file, new File("./Screenshots/Error.png"));
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

	public static void errormsg() throws IOException {

		String url1 = driver.getCurrentUrl();

		// Screenshot
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		String url2 = driver.getCurrentUrl();

		if (url1.contains(url2)) {
			String errorMessage = driver.findElement(By.xpath("//div[@class='CxRgyd']/div/div/div/div[2]/div/div"))
					.getText();
			System.out.println("The error after providing invalid email or invalid number:\n" + errorMessage);
		} else {
			String errorMessage = driver.findElement(By.xpath("//div[@class='DRS7Fe bxPAYd k6Zj8d']")).getText();
			System.out.println("******************************error message***************************************");

			System.out.println("The message after providing valid email or valid number:\n" + errorMessage);
		}

		System.out.println("************************************************************************************");

		reportPass("Error message is captured");

		logger = report.createTest("Browser closed");
		reportPass("Browser closed");
		reportPass("All cases are passed sucessfully");

	}
}
