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
import genericUtility.JavaUtility;
import genericUtility.WebDriverUtility;

public class ToCreateOrganizationWithIndustryandTypeDropdownTest extends BaseClass {
	
	@Test(groups="Regression")
	public void toCreateOrganizationWithIndustryandTypeDropdown_004() throws EncryptedDocumentException, IOException {

		// Step-3 : Navigate to Organization Link
		HomePage hp = new HomePage(driver);
		hp.getOrganizationsLink().click();

		// Step-4 : Click on create Organization look up image
		OrganizationPage op = new OrganizationPage(driver);
		op.getCreateOrganizationIcon().click();

		// Generate Random Numbers
		JavaUtility ju = new JavaUtility();

		// Step-5 : Create Organization with Mandatory fields
		ExcelFileUtility eUtil = new ExcelFileUtility();
		String organizationName = eUtil.toReadDataFromExcelFile("Organization_IndustryAndType", 1, 2) + ju.toGenerateRandomNumber();

		CreateOrganizationPage cop = new CreateOrganizationPage(driver);
		cop.getOrganizationNameTextfield().sendKeys(organizationName);

		// Step-6 : Select "Energy" in the Industry drop-down
		String industryType = eUtil.toReadDataFromExcelFile("Organization_IndustryAndType", 1, 3);

		WebDriverUtility wUtil = new WebDriverUtility();
		wUtil.toHandleDropdown(cop.getIndustryDropdown(), industryType);

		// Step-7 : Select "Customer" in the Type drop-down
		String type = eUtil.toReadDataFromExcelFile("Organization_IndustryAndType", 1, 4);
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

	}
}
