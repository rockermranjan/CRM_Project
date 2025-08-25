package contactTest;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import elementRepository_OR_objectRepository.ContactInformationPage;
import elementRepository_OR_objectRepository.ContactPage;
import elementRepository_OR_objectRepository.CreateContactPage;
import elementRepository_OR_objectRepository.HomePage;
import genericUtility.BaseClass;
import genericUtility.ExcelFileUtility;

@Listeners(genericUtility.ListenersImplementation.class)
public class ToCreateContactTest extends BaseClass {
	
	@Test(groups="smoke")
	public void  toCreateContact_001() throws  IOException {
		//WebDriver driver = null;
		HomePage hp= new HomePage(driver);
		hp.getContactsLink().click();
		ContactPage cp = new ContactPage(driver);
		cp.getCreateConatctIcon().click();
		ExcelFileUtility eutil = new ExcelFileUtility();
		String LASTNAME = eutil.toReadDataFromExcelFile("Contacts", 1, 2);
		CreateContactPage ccp = new CreateContactPage(driver);
		ccp.getLastnameTextfield().sendKeys(LASTNAME);
		ccp.getSaveButtonOnContactPage().click();
		//Fail
		Assert.fail();
		ContactInformationPage cip = new ContactInformationPage(driver);
		String lastname = cip.getHeaderElementOnContactPage().getText();
		if(lastname.contains(LASTNAME)) {
			System.out.println(lastname+"---Passed");
		}else {
			System.out.println(lastname+"---Failed");
		}
		
	}

}
