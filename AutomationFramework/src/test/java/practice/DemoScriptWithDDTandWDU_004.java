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

public class DemoScriptWithDDTandWDU_004 {

	public static void main(String[] args) throws IOException {

		PropertyFileUtility pUtil = new PropertyFileUtility();
		ExcelFileUtility eUtil = new ExcelFileUtility();
		WebDriverUtility wUtil = new WebDriverUtility();

		// to read data from property file
		String URL = pUtil.toReadDataFromPropertyFile("url");
		String BROWSER = pUtil.toReadDataFromPropertyFile("browser");
		String USERNAME = pUtil.toReadDataFromPropertyFile("username");
		String PASSWORD = pUtil.toReadDataFromPropertyFile("password");

		// to read data from Excel file
		String organizationName = eUtil.toReadDataFromExcelFile("Organization_IndustryAndType", 1, 2);
		String industryType = eUtil.toReadDataFromExcelFile("Organization_IndustryAndType", 1, 3);
		String type = eUtil.toReadDataFromExcelFile("Organization_IndustryAndType", 1, 4);

		// Step-1 : Launch Browser
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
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

		// Step-6 : Select "Energy" in the Industry drop-down with the help of Web
		// Driver Utility method
		WebElement industryDropdown = driver.findElement(By.xpath("//select[@name='industry']"));
		wUtil.toHandleDropdown(industryDropdown, industryType);

		// Step-7 : Select "Customer" in the Type drop-down with the help of Web Driver
		// Utility method
		WebElement typeDropdown = driver.findElement(By.xpath("//select[@name='accounttype']"));
		wUtil.toHandleDropdown(typeDropdown, type);

		// Step-8 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();

		// verify for Industry drop-down with the help of Web Driver Utility method
		String industryText = wUtil.toSelectFirstOption(industryDropdown);
		System.out.println("Option Selected from Industry drop-down : " + industryText);
		if (industryText.equals(industryType)) {
			System.out.println("Industry Dropdown Selection Verified : " + industryText);
		} else {
			System.out.println("Industry Dropdown Selection Failed. Selected : " + industryText);
		}

		// verify for Type drop-down with the help of Web Driver Utility method
		String typeText = wUtil.toSelectFirstOption(typeDropdown);
		System.out.println("Option Selected from Type drop-down : " + typeText);
		if (typeText.equals(type)) {
			System.out.println("Type dropdown selection verified : " + typeText);
		} else {
			System.out.println("Type dropdown selection Failed. Selected : " + typeText);
		}

		// Step-9 : Log-Out Application
		WebElement logoutIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		// to handle mouse hover action using web driver utility method
		wUtil.toMouseHover(driver, logoutIcon);

		driver.findElement(By.linkText("Sign Out")).click();

		// Step-10 : Close the Browser
		driver.quit();
	}

}
