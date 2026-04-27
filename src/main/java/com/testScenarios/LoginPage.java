package com.testScenarios;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import Base.Base;
import utils.Highlighter;

public class LoginPage extends Base {
	
	public static void loginbtn() throws InterruptedException, IOException {

		logger = report.createTest("Log-in in google account with invalid data");

		System.out.println("checkpoint for loginbtn");
		driver.get("https://www.zigwheels.com/");
		Thread.sleep(3000);
		System.out.println("checkpoint for relaoding zigwheels");
		
		// click on login button
		WebElement loginbtn = driver.findElement(By.id("des_lIcon"));
		Highlighter.highLightElement(driver, loginbtn);
		loginbtn.click();
		System.out.println("checkpoint for clicking login btn and done it");
		
		Thread.sleep(4000);
		
		//google button
		WebElement GoogleButton = driver.findElement(By.xpath("//*[@class='lgn-sc c-p txt-l pl-30 pr-30 googleSignIn']"));
		Highlighter.highLightElement(driver, GoogleButton);
		GoogleButton.click();
		
		System.out.println("checkpoint for clicking googlebtn");
		Thread.sleep(2000);

		reportPass("Google log-in account opened");

		//Actions action = new Actions(driver);
		//action.moveToElement(GoogleButton);
	}

	public static void switchwin() {
		String currentHandle = driver.getWindowHandle();

		for (String windowHandle : driver.getWindowHandles()) {
			if (!currentHandle.contentEquals(windowHandle)) {
				driver.switchTo().window(windowHandle);
				break;
			}
		}
	}       
	
	public void googlesignIn() {
		
		//enter sign in and click next
		WebElement inputTxtbox = driver.findElement(By.xpath("//input[@type='email']"));
		inputTxtbox.sendKeys("user@demo");
		
		//clikc next button
		WebElement nxtbutton = driver.findElement(By.xpath("//span[normalize-space()='Next']"));
		nxtbutton.click();
		
	}
	

}
