package organizationTest;

import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import elementRepository_OR_objectRepository.CreateOrganizationPage;
import elementRepository_OR_objectRepository.HomePage;
import elementRepository_OR_objectRepository.OrganizationPage;
import genericUtility.BaseClass;
import genericUtility.ExcelFileUtility;
import genericUtility.WebDriverUtility;

public class ToCreateOrganizationWithIndustryDropdownTest extends BaseClass {
	
	@Test(groups="Regression")
	public void toCreateOrganizationWithIndustryDropdown_003() throws EncryptedDocumentException, IOException {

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
		ExcelFileUtility eUtil = new ExcelFileUtility();
		String organizationName = eUtil.toReadDataFromExcelFile("OrganizationAndIndustry", 1, 2)+randomValue;
		CreateOrganizationPage cop = new CreateOrganizationPage(driver);
		cop.getOrganizationNameTextfield().sendKeys(organizationName + randomValue);

		// Step-6 : Select "Chemicals" in the Industry drop-down
		String industryName = eUtil.toReadDataFromExcelFile("OrganizationAndIndustry", 1, 3);
		WebDriverUtility wUtil = new WebDriverUtility();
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
	}
}
