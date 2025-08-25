package practice;

import java.io.IOException;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;

public class DemoScriptWithDDTandWDU_002 {

	public static void main(String[] args) throws IOException {

		PropertyFileUtility pUtil = new PropertyFileUtility();
		ExcelFileUtility eUtil = new ExcelFileUtility();
		WebDriverUtility wUtil = new WebDriverUtility();

		// to read data from property file
		String URL = pUtil.toReadDataFromPropertyFile("url");
		String BROWSER = pUtil.toReadDataFromPropertyFile("browser");
		String USERNAME = pUtil.toReadDataFromPropertyFile("username");
		String PASSWORD = pUtil.toReadDataFromPropertyFile("password");

		// to read data from Excel File
		String organizationName = eUtil.toReadDataFromExcelFile("Organization", 1, 2);

		// Step-1 : Launch Browser
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}

		// method to maximize the browser from Web Driver Utility
		wUtil.toMaximize(driver);
		// method for implicit wait from Web Driver Utility
		wUtil.waitForElement(driver);

		// Step-2 : Login to Application with Valid credentials
		driver.get(URL);
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();

		// Step-3 : Navigate to Organization Link
		driver.findElement(By.linkText("Organizations")).click();

		// Step-4 : Click on create Organization look up image
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();

		// Generate Random Numbers
		Random r = new Random();
		int randomValue = r.nextInt(1000);

		// Step-5 : Create Organization with Mandatory fields
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(organizationName + randomValue);

		// Step-6 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();
		String organizationNameDisplayed = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();

		if (organizationNameDisplayed.contains(organizationName + randomValue)) {
			System.out.println(organizationNameDisplayed + "-----Passed");
		} else {
			System.out.println(organizationNameDisplayed + "-----Failed");
		}

		// Step-7 : Log-Out Application
		WebElement logoutIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		// to handle mouse hover action using web driver utility method
		wUtil.toMouseHover(driver, logoutIcon);

		driver.findElement(By.linkText("Sign Out")).click();

		// Step-8 : Close the Browser
		driver.quit();
	}

}
