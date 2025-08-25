package practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import elementRepository_OR_objectRepository.ContactInformationPage;
import elementRepository_OR_objectRepository.ContactPage;
import elementRepository_OR_objectRepository.CreateContactPage;
import elementRepository_OR_objectRepository.HomePage;
import elementRepository_OR_objectRepository.LoginPage;
import genericUtility.BaseClass;
import genericUtility.ExcelFileUtility;
import genericUtility.PropertyFileUtility;
import genericUtility.WebDriverUtility;

public class DemoScriptwithDDTandWDUandPOM_001 extends BaseClass{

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
		String LASTNAME = eUtil.toReadDataFromExcelFile("Contacts", 1, 2);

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

		// Step-3 : Navigate to Contacts Link
		HomePage hp = new HomePage(driver);
		hp.getContactsLink().click();

		// Step-4 : Click on create Contact look up image
		ContactPage cp = new ContactPage(driver);
		cp.getCreateConatctIcon().click();

		// Step-5 : Create contact with Mandatory fields
		CreateContactPage ccp = new CreateContactPage(driver);
		ccp.getLastnameTextfield().sendKeys(LASTNAME);

		// Step-6 : Save And Verify
		ccp.getSaveButtonOnContactPage().click();
		
		// verification
		ContactInformationPage cip = new ContactInformationPage(driver);
		String nameDisplayed = cip.getHeaderElementOnContactPage().getText();

		if (nameDisplayed.contains(LASTNAME)) {
			System.out.println(nameDisplayed + ".....Passed");
		} else {
			System.out.println(nameDisplayed + ".....Failed");
		}

		// Step-7 : Log-Out Application
		wUtil.toMouseHover(driver, hp.getLogoutButton());

		hp.getSignoutElement().click();

		// Step-8 : Close the Browser
		driver.quit();
	}

}
