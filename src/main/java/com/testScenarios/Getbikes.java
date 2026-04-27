package com.testScenarios;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import Base.Base;
import utils.Highlighter;

public class Getbikes extends Base {

	
	public static  List<String[]> getbikes() throws IOException {

		 List<String[]> bikeList = new ArrayList<>();
		// WebElement element =
		// driver.findElement(By.xpath("//*[@id=\"modelList\"]/li[16]/span"));

		// change in above line of code due to xpath update
		
		 try{
			 WebElement element = driver.findElement(By.xpath("//*[@id='modelList']"));
			 Highlighter.highLightElement(driver, element);
		 }
		 catch(Exception e) {
			 System.out.println("Highlight skipped - Element no found.");
		 }

		
		//JavascriptExecutor executor = (JavascriptExecutor) driver;
		//executor.executeScript("arguments[0].click();", element);

		
		
		List<WebElement> bikeNames = driver
				.findElements(By.xpath("//Strong[@class='lnk-hvr block of-hid h-height txt-ulne']"));
		List<WebElement> bikePrices = driver.findElements(By.xpath("//div[@class='b fnt-15']"));
		List<WebElement> bikeLaunch = driver.findElements(By.xpath("//div[@class='clr-try fnt-14']"));
		int count = bikeNames.size();
		// count value

		//String priceTxt;
		System.out.println("********************************************************************");
		System.out.println("             		 Upcoming Bike Details:");
		System.out.println("********************************************************************");

		for (int i = 0; i < count; i++) {
			
			//storing the 
			String names = bikeNames.get(i).getText();
			String prices = bikePrices.get(i).getText();
			String launchDate = bikeLaunch.get(i).getText();
			
			//case-1 : Lakh format
			if(prices.endsWith(" Lakh")) {
				float price = Float.parseFloat(prices.replace("Rs. ","" ).replaceAll(" Lakh", ""));
				if (price < 4.0) {
					bikeList.add(new String[] {names, prices, launchDate});
					System.out.println(bikeNames.get(i).getText() + "\t" + bikePrices.get(i).getText() + "\t"
							+ bikeLaunch.get(i).getText());
				}
			}
			
			//case-2: for price
			else if(prices.contains("Price")) {
				bikeList.add(new String[] {names, prices, launchDate});
				System.out.println(bikeNames.get(i).getText() + "\t" + bikePrices.get(i).getText() + "\t"
						+ bikeLaunch.get(i).getText());
			}
			
			//case-3: for Rupees format
			else {
				int price = Integer.parseInt(prices.replace("Rs. ", "").replaceAll(",", ""));
				if(price < 400000) {
					bikeList.add(new String[] {names, prices, launchDate});
					System.out.println(bikeNames.get(i).getText() + "\t" + bikePrices.get(i).getText() + "\t"
							+ bikeLaunch.get(i).getText());
				}
				
			}
			
			
			//below is old logic and somewhat unstructured
			
			/*
			
			priceTxt = bikePrices.get(i).getText();
			if (priceTxt.endsWith(" Lakh")) {
				// converting text into float value for comparison
				float price1 = Float.parseFloat(priceTxt.replaceAll("Rs. ", "").replaceAll(" Lakh", ""));

				if (price1 < 4.00) {
					System.out.println(bikeNames.get(i).getText() + "\t" + bikePrices.get(i).getText() + "\t"
							+ bikeLaunch.get(i).getText());
				}
			} else if (priceTxt.contains("Price")) {
				System.out.println(bikeNames.get(i).getText() + "\t" + bikePrices.get(i).getText() + "\t"
						+ bikeLaunch.get(i).getText());

			} else if (!priceTxt.endsWith(" Lakh")) {
				// int price2 = Integer.parseInt(priceTxt.replaceAll("Rs. ", ""));
				int price = Integer.parseInt(priceTxt.replaceAll("Rs. ", "").replaceAll(",", ""));
				// float price = Float.parseFloat(priceTxt.replaceAll("Rs. ", "").replaceAll("
				// Lakh", ""));

				if (price < 400000) {
					System.out.println(bikeNames.get(i).getText() + "\t" + bikePrices.get(i).getText() + "\t"
							+ bikeLaunch.get(i).getText());
				}
			}
			
			*/

		}

		reportPass("List of upcoming bikes of Honda under 4 Lac is displayed");

		return bikeList;
	}

}
