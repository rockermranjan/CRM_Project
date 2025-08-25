package elementRepository_OR_objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ChildWindow {

	public ChildWindow(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "ABC")
	private WebElement orgNameABC;
	
	@FindBy(linkText = "CDE")
	private WebElement orgNameCDE;

	public WebElement getOrgNameABC() {
		return orgNameABC;
	}

	public WebElement getOrgNameCDE() {
		return orgNameCDE;
	}


}


