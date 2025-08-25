package elementRepository_OR_objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindAll({ @FindBy(linkText = "Contacts"), @FindBy(xpath = "//a[@href='index.php?module=Contacts&action=index']") })
	private WebElement contactsLink;

	@FindAll({ @FindBy(linkText = "Organizations"),
			@FindBy(xpath = "//a[@href='index.php?module=Accounts&action=index']") })
	private WebElement organizationsLink;

	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement logoutElement;

	@FindAll({ @FindBy(linkText = "Sign Out"), @FindBy(xpath = "//a[@href='index.php?module=Users&action=Logout']") })
	private WebElement signoutElement;

	public WebElement getContactsLink() {
		return contactsLink;
	}

	public WebElement getOrganizationsLink() {
		return organizationsLink;
	}

	public WebElement getLogoutButton() {
		return logoutElement;
	}

	public WebElement getSignoutElement() {
		return signoutElement;
	}
}
