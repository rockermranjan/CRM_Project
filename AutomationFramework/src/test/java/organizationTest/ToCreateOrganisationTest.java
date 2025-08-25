package organizationTest;

import java.io.IOException;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import elementRepository_OR_objectRepository.CreateOrganizationPage;
import elementRepository_OR_objectRepository.HomePage;
import elementRepository_OR_objectRepository.OrganizationInformationPage;
import elementRepository_OR_objectRepository.OrganizationPage;
import genericUtility.BaseClass;
import genericUtility.ExcelFileUtility;

public class ToCreateOrganisationTest extends BaseClass{
	
	@Test(groups="Regression")
	public void toCreateOrganization_002() throws EncryptedDocumentException, IOException {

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
		String organizationName = eUtil.toReadDataFromExcelFile("Organization", 1, 2)+randomValue;

		CreateOrganizationPage cop = new CreateOrganizationPage(driver);
		cop.getOrganizationNameTextfield().sendKeys(organizationName + randomValue);

		// Step-6 : Save And Verify
		cop.getSaveButtonOnOrganizationPage().click();

		// verification
		OrganizationInformationPage oip = new OrganizationInformationPage(driver);
		String organizationNameDisplayed = oip.getHeaderElementOnOrganizationPage().getText();

		if (organizationNameDisplayed.contains(organizationName + randomValue)) {
			System.out.println(organizationNameDisplayed + "-----Passed");
		} else {
			System.out.println(organizationNameDisplayed + "-----Failed");
		}

	}
}
