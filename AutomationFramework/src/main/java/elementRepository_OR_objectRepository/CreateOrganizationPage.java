package elementRepository_OR_objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateOrganizationPage {

	public CreateOrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "accountname")
	private WebElement organizationNameTextfield;

	@FindBy(xpath = "//select[@name='industry']")
	private WebElement industryDropdown;

	@FindBy(xpath = "//select[@name='accounttype']")
	private WebElement typeDropdown;

	@FindAll({ @FindBy(name = "button"),
			@FindBy(xpath = "(//input[(@title='Save [Alt+S]') and (@value='  Save  ')])[1]") })
	private WebElement saveButtonOnOrganizationPage;

	@FindAll({ @FindBy(xpath = "//option[@value='Chemicals']"),
			@FindBy(xpath = "//option[normalize-space()='Chemicals']") })
	private WebElement industryTypeChemicals;

	@FindAll({ @FindBy(xpath = "//option[@value='Energy']"), @FindBy(xpath = "//option[normalize-space()='Energy']") })
	private WebElement industryTypeEnergy;

	@FindAll({ @FindBy(xpath = "//option[@value='Customer']"),
			@FindBy(xpath = "//option[normalize-space()='Customer']") })
	private WebElement typeCustomer;

	public WebElement getOrganizationNameTextfield() {
		return organizationNameTextfield;
	}

	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}

	public WebElement getTypeDropdown() {
		return typeDropdown;
	}

	public WebElement getSaveButtonOnOrganizationPage() {
		return saveButtonOnOrganizationPage;
	}

	public WebElement getIndustryTypeChemicals() {
		return industryTypeChemicals;
	}

	public WebElement getIndustryTypeEnergy() {
		return industryTypeEnergy;
	}

	public WebElement getTypeCustomer() {
		return typeCustomer;
	}


}
