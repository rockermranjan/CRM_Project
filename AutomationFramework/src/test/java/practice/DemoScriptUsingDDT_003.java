package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class DemoScriptUsingDDT_003 {

	public static void main(String[] args) throws IOException {

		// to read data from Property File
		FileInputStream pfis = new FileInputStream(".\\src\\test\\resources\\commonDataVTiger.properties");
		Properties prop = new Properties();
		prop.load(pfis);
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		String PASSWORD = prop.getProperty("password");
		String BROWSER = prop.getProperty("browser");

		// to read data from Excel File
		FileInputStream efis = new FileInputStream(".\\src\\test\\resources\\testDataVTiger.xlsx");
		Workbook wb = WorkbookFactory.create(efis);
		String organizationName = wb.getSheet("OrganizationAndIndustry").getRow(1).getCell(2).toString();
		String industryName = wb.getSheet("OrganizationAndIndustry").getRow(1).getCell(3).toString();

		// Step-1 : Launch Browser
		WebDriver driver = null;
		if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("edge")) {
			driver = new EdgeDriver();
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

		// Step-6 : Select "Chemicals" in the Industry drop-down
		WebElement industryDropdown = driver.findElement(By.xpath("//select[@name='industry']"));
		Select select = new Select(industryDropdown);
		select.selectByValue(industryName);

		// Step-7 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();

		WebElement selectedOption = select.getFirstSelectedOption();
		String selectedText = selectedOption.getText();
		System.out.println(selectedText);

		if (selectedText.equals(industryName)) {
			System.out.println("Dropdown selection verified : " + selectedText);
		} else {
			System.out.println("Dropdown selection Failed. Selected : " + selectedText);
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
