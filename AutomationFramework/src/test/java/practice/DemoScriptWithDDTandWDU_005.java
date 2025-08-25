package practice;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;

public class DemoScriptWithDDTandWDU_005 {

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
		String LASTNAME = eUtil.toReadDataFromExcelFile("Contacts", 2, 2);
		String ORGANIZATIONNAME = eUtil.toReadDataFromExcelFile("Organization", 4, 2);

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

		// Step-3 : Navigate to Contacts Link
		driver.findElement(By.linkText("Contacts")).click();

		// Step-4 : Click on create Contact look up image
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();

		// Step-5 : Create contact with Mandatory fields
		driver.findElement(By.name("lastname")).sendKeys(LASTNAME);

		// Step-6 : Select the Organization from the Organization look up image
		driver.findElement(By.xpath("//img[contains(@onclick,'return window.open')]")).click();

		// identify the title of parent window
		String titleOfParentWindow = driver.getTitle();

		// identify the title of child window
		String titleOfChildWindow = "";

		// method to switch from parent window to child window from Web Driver Utility
		wUtil.toSwitchWindow(driver, titleOfChildWindow);
		driver.findElement(By.xpath("//a[text()='Stark Corporation508']")).click();

		// method to switch from child window to parent window from Web Driver Utility
		wUtil.toSwitchWindow(driver, titleOfParentWindow);

		// Step-7 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();

		String nameDisplayed = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		System.out.println("On Contacts page Name displayed : " + nameDisplayed);
		if (nameDisplayed.contains(LASTNAME)) {
			System.out.println(nameDisplayed + "-----Passed");
		} else {
			System.out.println(nameDisplayed + "-----Failed");
		}

		String organizationNameDisplayed = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		System.out.println("Organization Name displayed : " + organizationNameDisplayed);
		if (organizationNameDisplayed.contains(ORGANIZATIONNAME)) {
			System.out.println(organizationNameDisplayed + "-----Verified");
		} else {
			System.out.println(organizationNameDisplayed + "-----Failed");
		}

		// Step-8 : Log-Out Application
		WebElement logoutIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		// to handle mouse hover action using web driver utility method
		wUtil.toMouseHover(driver, logoutIcon);

		driver.findElement(By.linkText("Sign Out")).click();

		// Step-9 : Close the Browser
		driver.quit();
	}

}
