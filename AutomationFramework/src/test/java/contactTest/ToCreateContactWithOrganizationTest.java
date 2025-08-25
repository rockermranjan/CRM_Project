package contactTest;

import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import elementRepository_OR_objectRepository.ChildWindow;
import elementRepository_OR_objectRepository.ContactInformationPage;
import elementRepository_OR_objectRepository.ContactPage;
import elementRepository_OR_objectRepository.CreateContactPage;
import elementRepository_OR_objectRepository.HomePage;
import genericUtility.BaseClass;
import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;

public class ToCreateContactWithOrganizationTest extends BaseClass {
	
	@Test(groups="smoke")
	public void toCreateContactWithOrganization_005() throws EncryptedDocumentException, IOException {

		// Step-3 : Navigate to Contacts Link
		HomePage hp = new HomePage(driver);
		hp.getContactsLink().click();

		// Step-4 : Click on create Contact look up image
		ContactPage cp = new ContactPage(driver);
		cp.getCreateConatctIcon().click();
		
		// Generate Random Numbers
				Random r = new Random();
				int randomValue = r.nextInt(1000);

		// Step-5 : Create contact with Mandatory fields
		ExcelFileUtility eUtil = new ExcelFileUtility();
		String LASTNAME = eUtil.toReadDataFromExcelFile("Contacts", 2, 2);
		String ORGANIZATIONNAME = eUtil.toReadDataFromExcelFile("Organization", 4, 2)+randomValue;

		CreateContactPage ccp = new CreateContactPage(driver);
		ccp.getLastnameTextfield().sendKeys(LASTNAME);

		// Step-6 : Select the Organization from the Organization look up image
		ccp.getOrganizationNameImage().click();

		// identify the title of parent window
		String titleOfParentWindow = driver.getTitle();

		// identify the title of child window
		String titleOfChildWindow = "";

		// creating object of child window POM class
		ChildWindow cw = new ChildWindow(driver);

		// method to switch from parent window to child window from Web Driver Utility
		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.toSwitchWindow(driver, titleOfChildWindow);

		String organizationNameDisplayed = cw.getOrgNameABC().getText();

		cw.getOrgNameABC().click();

		// method to switch from child window to parent window from Web Driver Utility
		wUtil.toSwitchWindow(driver, titleOfParentWindow);

		// Step-7 : Save And Verify
		ccp.getSaveButtonOnContactPage().click();

		// verification
		ContactInformationPage cip = new ContactInformationPage(driver);
		String nameDisplayed = cip.getHeaderElementOnContactPage().getText();
		System.out.println("On Contacts page Name displayed : " + nameDisplayed);
		if (nameDisplayed.contains(LASTNAME)) {
			System.out.println(nameDisplayed + "-----Passed");
		} else {
			System.out.println(nameDisplayed + "-----Failed");
		}

		System.out.println("Organization Name displayed : " + organizationNameDisplayed);
		if (organizationNameDisplayed.contains(ORGANIZATIONNAME)) {
			System.out.println(organizationNameDisplayed + "-----Verified");
		} else {
			System.out.println(organizationNameDisplayed + "-----Failed");
		}

	}
}
