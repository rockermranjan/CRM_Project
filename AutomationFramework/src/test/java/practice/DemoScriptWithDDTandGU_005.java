package practice;

import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;

public class DemoScriptWithDDTandGU_005 {

	public static void main(String[] args) throws IOException {

		// to read data from Property file
		PropertyFileUtility pUtil = new PropertyFileUtility();
		String URL = pUtil.toReadDataFromPropertyFile("url");
		String BROWSER = pUtil.toReadDataFromPropertyFile("browser");
		String USERNAME = pUtil.toReadDataFromPropertyFile("username");
		String PASSWORD = pUtil.toReadDataFromPropertyFile("password");

		// to read data from Excel file
		ExcelFileUtility eUtil = new ExcelFileUtility();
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
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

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

		String parentId = driver.getWindowHandle();

		Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parentId);

		for (String childId : allIds) {
			driver.switchTo().window(childId);
			System.out.println("Title of child window: " + driver.getTitle());
		}

		driver.findElement(By.linkText("Stark Corporation508")).click();

		driver.switchTo().window(parentId);

		// Step-7 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();

		String nameDisplayed = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();

		if (nameDisplayed.contains(LASTNAME)) {
			System.out.println(nameDisplayed + "-----Passed");
		} else {
			System.out.println(nameDisplayed + "-----Failed");
		}

		String organizationNameDisplayed = driver.findElement(By.id("mouseArea_Organization Name")).getText();

		if (organizationNameDisplayed.contains(ORGANIZATIONNAME)) {
			System.out.println(organizationNameDisplayed + "-----Verified");
		} else {
			System.out.println(organizationNameDisplayed + "-----Failed");
		}

		// Step-8 : Log-Out Application
		WebElement logoutIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		// to handle mouse hover action
		Actions action = new Actions(driver);
		action.moveToElement(logoutIcon).perform();

		driver.findElement(By.linkText("Sign Out")).click();

		// Step-9 : Close the Browser
		driver.quit();

	}

}
