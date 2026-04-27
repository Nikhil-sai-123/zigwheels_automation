package testSuits;

import java.io.IOException;


import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.testScenarios.Getbikes;
import com.testScenarios.Getusedcars;
import com.testScenarios.LoginPage;
import com.testScenarios.zigwheels;

import Base.Base;
import utils.Excel_Export;

public class TestCases extends Base {

	zigwheels zig = new zigwheels();

	@BeforeTest
	public void invokeBrowser() {
		logger = report.createTest("Setting up Browser");

		zig.invokeBrowser();
		reportPass("Browser is Invoked");
	}

	@Test(priority = 1)
	public void testmethods() throws InterruptedException, IOException {
		zig.OpenUrl();
		zigwheels.hoverdropdown();
		
		//zigwheels.scrolldown();
		//zigwheels.selectdropdown();
		zigwheels.selectoption();
		//Getbikes.getbikes();
		Excel_Export.writeDataToExcel("./output_excel_file/ZigWheels.xlsx", Getbikes.getbikes(), Getusedcars.getpopularcarmodels());
		
		
		//zigwheels.scrollup();
		//Getusedcars.getpopularcarmodels();
		
		zig.OpenUrl();
		
		LoginPage.loginbtn();
		zigwheels.capturescreenshot();
		LoginPage.switchwin();
		//ReadExcelData.getExcelData();
		zigwheels.capturescreenshot();
		

	}


	@AfterTest
	public void closeBrowser() {
		zig.endReport();
		zig.closeBrowser();

	}

}
