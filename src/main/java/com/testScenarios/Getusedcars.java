package com.testScenarios;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Base.Base;
import utils.Highlighter;

public class Getusedcars extends Base {

	public static List<String[]> getpopularcarmodels() throws IOException, InterruptedException {

		
		logger = report.createTest("Popular models of Used Cars from Chennai");

		// commenting below few lines of code due to updates
		/*
		 * WebElement Usedcars = driver.findElement(By.linkText("Used Cars"));
		 * Highlighter.highLightElement(driver, Usedcars); Actions action1 = new
		 * Actions(driver); action1.moveToElement(Usedcars).build().perform();
		 */

		// To select Used cars we need to hover over More dropdown and select Used cars
		// option under it.
		// below element is used to hover over More dropdown
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("window.scrollBy(0,-1500)", "");
		
		
		WebElement More = driver.findElement(By.xpath("//ul[@class='h-d-nav fnt-15 pl-0 txt-c ']/li[5]"));

		Highlighter.highLightElement(driver, More);
		Actions action = new Actions(driver);
		action.moveToElement(More).build().perform();

		// click the Used Cars after hovering
		WebElement Usedcarsoption = driver
				.findElement(By.xpath("//ul[@class='h-d-nav fnt-15 pl-0 txt-c ']/li[5]/ul/li[2]"));
		Highlighter.highLightElement(driver, Usedcarsoption);
		Usedcarsoption.click();
		reportPass("From More drop-down, Used Cars selected");

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(3000);

		// click the chennai city option
		// WebElement path2 =
		// driver.findElement(By.xpath("//span[@onclick=\"goToUrl('/used-car/Chennai')\"]"));

		// changing the above xpath
		WebElement chennaioption = driver
				.findElement(By.xpath("//*[@class='modal in']/div/div/div[2]/div[1]/div/div[3]/ul/li[7]"));
		Highlighter.highLightElement(driver, chennaioption);

		
		chennaioption.click();
		reportPass("Chennai city is selected");

		System.out.println(
				"*********************************UsedCars***************************************************");

		// new logic for used cars list elements

		/*
		// get total count first
		int totalCars = driver
				.findElements(By.xpath("//*[@class='col-lg-8 zw-sr-GridWidth col-sm-7 pr-0 pl-0 zw-sr-padding']/div/a"))
				.size();

		System.out.println("Total cars found: " + totalCars);

		// now find each element fresh every iteration
		for (int i = 0; i < totalCars; i++) {

			// re-find the entire list each time
			List<WebElement> usedcars = driver.findElements(By.xpath("//*[@class='col-lg-8 zw-sr-GridWidth col-sm-7 pr-0 pl-0 zw-sr-padding']/div/a"));

			String carName = usedcars.get(i).getText();
			System.out.println("Index " + i + " : '" + carName + "'");

			Thread.sleep(300);
		}
		*/

		JavascriptExecutor js = (JavascriptExecutor) driver;

		int totalCars = driver.findElements(
		    By.xpath("//*[@class='col-lg-8 zw-sr-GridWidth col-sm-7 pr-0 pl-0 zw-sr-padding']/div/a")).size();

		System.out.println("Total: " + totalCars);
		
		List<String[]> carsList = new ArrayList<>();

		for(int i = 0; i < totalCars; i++) {

		    // re-find list fresh
		    List<WebElement> usedcars = driver.findElements(
		        By.xpath("//*[@class='col-lg-8 zw-sr-GridWidth col-sm-7 pr-0 pl-0 zw-sr-padding']/div/a"));
		    
		    // scroll that element into view
		    js.executeScript("arguments[0].scrollIntoView(true);", 
		                      usedcars.get(i));
		    
		    // wait for text to load after scroll
		    Thread.sleep(800);
		    
		    // re-find AGAIN after scroll — freshest reference
		    List<WebElement> refreshed = driver.findElements(
		        By.xpath("//*[@class='col-lg-8 zw-sr-GridWidth col-sm-7 pr-0 pl-0 zw-sr-padding']/div/a"));
		    
		    String carsname = refreshed.get(i).getText();
		    System.out.println("Index " + i + " : '" + carsname + "'");
		    carsList.add(new String[] {carsname});
		}
		// old logic remains unchanged below

		/*
		// getting used cars names
		Thread.sleep(3000);
		List<WebElement> Used_cars_names = driver.findElements(
				By.xpath("//*[@class='col-lg-8 zw-sr-GridWidth col-sm-7 pr-0 pl-0 zw-sr-padding']/div/a"));
		for (int i = 0; i < Used_cars_names.size(); i++) {
			/// System.out.println("Used cars_names " + Used_cars_names.get(i).getText());
			System.out.println("Index " + i + " : '" + Used_cars_names.get(i).getText() + "'");

		}
		*/

		System.out.println("checkpoint for list completion");
		reportPass("Popular models of Used Cars from Chennai is displayed");

		// commenting below lines of code due to update in website
		/*
		 * WebElement p = driver .findElement(By.xpath(
		 * "/html/body/div[11]/div/div[1]/div[1]/div[1]/div[2]/ul/li[2]/div[2]/div[5]/ul"
		 * )); Highlighter.highLightElement(driver, p);
		 * 
		 * String Text = p.getText(); System.out.println(Text);
		 */

		System.out.println("************************End of Cars list******************");
		return carsList;
	}

}
