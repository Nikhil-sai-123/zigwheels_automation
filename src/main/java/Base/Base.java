package Base;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ExtentReportManager;

public class Base {

	public static WebDriver driver;
	public static Properties prop;
	public static WebDriverWait wait;
	public static ExtentReports report = ExtentReportManager.getReportInstance();
	public static ExtentTest logger;

	// To call different browsers
	public void invokeBrowser() {
		prop = new Properties();

		try {
			prop.load(new FileInputStream(
					System.getProperty("user.dir") + "/src/main/java/Configuration/config.properties"));
		} catch (Exception e) {
			e.printStackTrace();
		}

		// To Open Chrome Browser
		if (prop.getProperty("browserName").equalsIgnoreCase("chrome")) {

			WebDriverManager.chromedriver().setup(); 
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
			options.addArguments("--disable-notifications");
			driver = new ChromeDriver(options);
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		}

		// To Open Firefox Browser
		else if (prop.getProperty("browserName").equalsIgnoreCase("firefox")) {

			WebDriverManager.firefoxdriver().setup(); 
			FirefoxOptions options = new FirefoxOptions();
			
			options.addArguments("--disable-notifications");
			driver = new FirefoxDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		}
		else if(prop.getProperty("browserName").equalsIgnoreCase("edge")) {
			EdgeOptions options = new EdgeOptions();
			options.addArguments("--disable-notifications");
			driver = new EdgeDriver(options);

			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
		}
		

		// To maximize the Browser Window
		driver.manage().window().maximize();

		// Applying Implicit Wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

	}

	// Function to show the failed test cases in the report
	public void reportFail(String report) {
		logger.log(Status.FAIL, report);
	}

	// Function to show the passed test cases in the report
	public static void reportPass(String report) {
		logger.log(Status.PASS, report);
	}

	// Applying Explicit Wait
	public static void wait(int sec, By locator) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
		wait.until(ExpectedConditions.elementToBeClickable(locator));
	}

	// To input all data to the report
	public void endReport() {
		report.flush();
	}

	// To close the Browser
	public void closeBrowser() {

		driver.quit();
	}

}
