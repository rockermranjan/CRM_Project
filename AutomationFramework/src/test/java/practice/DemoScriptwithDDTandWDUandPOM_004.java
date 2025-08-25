package practice;

import java.io.IOException;
import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import elementRepository_OR_objectRepository.CreateOrganizationPage;
import elementRepository_OR_objectRepository.HomePage;
import elementRepository_OR_objectRepository.LoginPage;
import elementRepository_OR_objectRepository.OrganizationPage;
import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;

public class DemoScriptwithDDTandWDUandPOM_004 {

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

		LoginPage lp = new LoginPage(driver);
		lp.getUsernameTextfield().sendKeys(USERNAME);
		lp.getPassword().sendKeys(PASSWORD);
		lp.getLoginButton().click();

		// Step-3 : Navigate to Organization Link
		HomePage hp = new HomePage(driver);
		hp.getOrganizationsLink().click();

		// Step-4 : Click on create Organization look up image
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateOrganizationIcon().click();

		// Generate Random Numbers
		Random r = new Random();
		int randomValue = r.nextInt(1000);

		// Step-5 : Create Organization with Mandatory fields
		CreateOrganizationPage cop = new CreateOrganizationPage(driver);
		cop.getOrganizationNameTextfield().sendKeys(organizationName + randomValue);

		// Step-6 : Select "Energy" in the Industry drop-down
		wUtil.toHandleDropdown(cop.getIndustryDropdown(), industryType);

		// Step-7 : Select "Customer" in the Type drop-down
		wUtil.toHandleDropdown(cop.getTypeDropdown(), type);

		// Step-8 : Save And Verify
		cop.getSaveButtonOnOrganizationPage().click();

		// verification for industry drop-down
		String selectedText = wUtil.toSelectFirstOption(cop.getIndustryDropdown());
		System.out.println("Option Selected from Industry drop-down : " + selectedText);

		if (selectedText.equals(industryType)) {
			System.out.println("Dropdown selection verified : " + selectedText);
		} else {
			System.out.println("Dropdown selection Failed. Selected : " + selectedText);
		}

		// verification for type drop-down
		String typeText = wUtil.toSelectFirstOption(cop.getTypeDropdown());
		System.out.println("Option Selected from Type drop-down : " + typeText);
		if (typeText.equals(type)) {
			System.out.println("Type dropdown selection verified : " + typeText);
		} else {
			System.out.println("Type dropdown selection Failed. Selected : " + typeText);
		}

		// Step-9 : Log-Out Application
		wUtil.toMouseHover(driver, hp.getLogoutButton());

		hp.getSignoutElement().click();

		// Step-10 : Close the Browser
		driver.quit();
	}

}
