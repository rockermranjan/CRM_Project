package practice;

import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;

public class DemoScriptWithDDTandGU_004 {

	public static void main(String[] args) throws IOException {

		// to read data from Property file
		PropertyFileUtility pUtil = new PropertyFileUtility();
		String URL = pUtil.toReadDataFromPropertyFile("url");
		String BROWSER = pUtil.toReadDataFromPropertyFile("browser");
		String USERNAME = pUtil.toReadDataFromPropertyFile("username");
		String PASSWORD = pUtil.toReadDataFromPropertyFile("password");

		// to read data from Excel file
		ExcelFileUtility eUtil = new ExcelFileUtility();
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
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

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

		// Step-6 : Select "Energy" in the Industry drop-down
		WebElement industryDropdown = driver.findElement(By.xpath("//select[@name='industry']"));
		Select selectIndustryDropdown = new Select(industryDropdown);
		selectIndustryDropdown.selectByValue(industryType);

		// Step-7 : Select "Customer" in the Type drop-down
		WebElement typeDropdown = driver.findElement(By.xpath("//select[@name='accounttype']"));
		Select selectTypeDropdown = new Select(typeDropdown);
		selectTypeDropdown.selectByValue(type);

		// Step-8 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();

		// verify for Industry drop-down
		String industryText = selectIndustryDropdown.getFirstSelectedOption().getText();
		System.out.println(industryText);
		if (industryText.equals(industryType)) {
			System.out.println("Industry Dropdown Selection Verified : " + industryText);
		} else {
			System.out.println("Industry Dropdown Selection Failed. Selected : " + industryText);
		}

		// verify for Type drop-down
		String typeText = selectTypeDropdown.getFirstSelectedOption().getText();
		System.out.println(typeText);
		if (typeText.equals(type)) {
			System.out.println("Type dropdown selection verified : " + typeText);
		} else {
			System.out.println("Type dropdown selection Failed. Selected : " + typeText);
		}

		// Step-9 : Log-Out Application
		WebElement logoutIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		// to handle mouse hover action
		Actions action = new Actions(driver);
		action.moveToElement(logoutIcon).perform();

		driver.findElement(By.linkText("Sign Out")).click();

		// Step-10 : Close the Browser
		driver.quit();

	}

}
