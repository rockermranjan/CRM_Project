package elementRepository_OR_objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInformationPage {

	public OrganizationInformationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindAll({ @FindBy(className = "dvHeaderText"), @FindBy(xpath = "//span[@class='dvHeaderText']") })
	private WebElement headerElementOnOrganizationPage;

	public WebElement getHeaderElementOnOrganizationPage() {
		return headerElementOnOrganizationPage;
	}


}
