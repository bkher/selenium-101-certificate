package selenium101.selenium101;


import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import driver.DriverFactory;

public class BaseTest {
	protected WebDriver driver;

	@BeforeMethod(alwaysRun = true)
	@Parameters({ "browser" })
	public void setUp( @Optional("chrome")String browser) {
		DriverFactory.initDriver(browser);
		driver = DriverFactory.getDriver();
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}