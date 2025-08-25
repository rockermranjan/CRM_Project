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

public class DemoScriptwithDDTandWDUandPOM_003 {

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
		String organizationName = eUtil.toReadDataFromExcelFile("OrganizationAndIndustry", 1, 2);
		String industryName = eUtil.toReadDataFromExcelFile("OrganizationAndIndustry", 1, 3);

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

		// Step-6 : Select "Chemicals" in the Industry drop-down
		wUtil.toHandleDropdown(cop.getIndustryDropdown(), industryName);

		// Step-7 : Save And Verify
		cop.getSaveButtonOnOrganizationPage().click();
		
		// verification
		String selectedText = wUtil.toSelectFirstOption(cop.getIndustryDropdown());
		System.out.println("Option Selected from Industry drop-down : " + selectedText);

		if (selectedText.equals(industryName)) {
			System.out.println("Dropdown selection verified : " + selectedText);
		} else {
			System.out.println("Dropdown selection Failed. Selected : " + selectedText);
		}

		// Step-7 : Log-Out Application
				wUtil.toMouseHover(driver, hp.getLogoutButton());

				hp.getSignoutElement().click();

				// Step-8 : Close the Browser
				driver.quit();

	}

}
