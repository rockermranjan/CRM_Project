package elementRepository_OR_objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {

	public CreateContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindAll({ @FindBy(name = "lastname"), @FindBy(xpath = "//input[@name='lastname']") })
	private WebElement lastnameTextfield;

	@FindAll({ @FindBy(name = "button"), @FindBy(xpath = "//input[@class='crmButton small save']") })
	private WebElement saveButtonOnContactPage;

	@FindBy(xpath = "//img[contains(@onclick,'return window.open')]")
	private WebElement organizationNameImage;

	public WebElement getLastnameTextfield() {
		return lastnameTextfield;
	}

	public WebElement getSaveButtonOnContactPage() {
		return saveButtonOnContactPage;
	}

	public WebElement getOrganizationNameImage() {
		return organizationNameImage;
	}
}
