package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoScriptUsingDDT_005 {

	public static void main(String[] args) throws IOException {

		// to read data from Property file
		FileInputStream pfis = new FileInputStream(".\\src\\test\\resources\\commonDataVTiger.properties");
		Properties prop = new Properties();
		prop.load(pfis);
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		String BROWSER = prop.getProperty("browser");

		// to read data from Excel file
		FileInputStream efis = new FileInputStream(".\\src\\test\\resources\\testDataVTiger.xlsx");
		Workbook wb = WorkbookFactory.create(efis);
		String LASTNAME = wb.getSheet("Contacts").getRow(2).getCell(2).toString();
		String ORGANIZATIONNAME = wb.getSheet("Organization").getRow(4).getCell(2).toString();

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
