package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This Class consist of methods related to WebDriver. It is used to maximize,
 * minimize, implicit wait, Explicit Wait, to handle Drop-down, to handle
 * frames, to handle Mouse Actions, to handle Pop-up, to switch between windows
 * and to take screenshot
 * 
 * @author 91958
 *
 */
public class WebDriverUtility {

	/**
	 * This method is used to maximize browser provided driver
	 * 
	 * @param driver
	 */
	public void toMaximize(WebDriver driver) {
		driver.manage().window().maximize();
	}

	/**
	 * This method is used to minimize browser provided driver
	 * 
	 * @param driver
	 */
	public void toMinimize(WebDriver driver) {
		driver.manage().window().minimize();
	}

	/**
	 * This method is used to wait until element get loaded in Web-page(Implicit
	 * wait)
	 * 
	 * @param driver
	 */
	public void waitForElement(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}

	/**
	 * This method will wait until the element is click able provided driver and
	 * element
	 * 
	 * @param driver
	 * @param element
	 */
	public void elementToBeClickable(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	/**
	 * This method will wait until the element is visible provided driver and
	 * element
	 * 
	 * @param driver
	 * @param element
	 */
	public void visibilityOfElement(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	/**
	 * This method is used to handle drop-down using index provided with drop-down
	 * element and index
	 * 
	 * @param element
	 * @param index
	 */
	public void toHandleDropdown(WebElement element, int index) {
		Select select = new Select(element);
		select.selectByIndex(index);
	}

	/**
	 * This method is used to handle drop-down using value provided with drop-down
	 * element and value
	 * 
	 * @param element
	 * @param value
	 */
	public void toHandleDropdown(WebElement element, String value) {
		Select select = new Select(element);
		select.selectByValue(value);
	}

	/**
	 * This method is used to handle drop-down using visible text provided with
	 * drop-down element and visible text
	 * 
	 * @param text
	 * @param element
	 */
	public void toHandleDropdown(String text, WebElement element) {
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}

	/**
	 * This method will switch driver control to frame using index
	 * 
	 * @param driver
	 * @param index
	 */
	public void toHandleFrame(WebDriver driver, int index) {
		driver.switchTo().frame(index);
	}

	/**
	 * This method will switch driver control to frame using name or id
	 * 
	 * @param driver
	 * @param name_id
	 */
	public void toHandleFrame(WebDriver driver, String name_id) {
		driver.switchTo().frame(name_id);
	}

	/**
	 * This method will switch driver control to frame using web element
	 * 
	 * @param driver
	 * @param element
	 */
	public void toHandleFrame(WebDriver driver, WebElement element) {
		driver.switchTo().frame(element);
	}

	/**
	 * This method will switch driver control back to main page
	 * 
	 * @param driver
	 */
	public void toSwitchBackFromFrame(WebDriver driver) {
		driver.switchTo().defaultContent();
	}

	/**
	 * This method is used to perform mouse hover action on element provided with
	 * driver and element
	 * 
	 * @param driver
	 * @param element
	 */
	public void toMouseHover(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();
	}

	/**
	 * This method is used to perform right click action on element provided with
	 * driver and element
	 * 
	 * @param driver
	 * @param element
	 */
	public void toRightClick(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.contextClick(element).perform();
	}

	/**
	 * This method is used to perform double click action on element provided with
	 * driver and element
	 * 
	 * @param driver
	 * @param element
	 */
	public void toDoubleClick(WebDriver driver, WebElement element) {
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
	}

	/**
	 * This method is used to perform drag and drop action on element provided with
	 * driver, source element and target element
	 * 
	 * @param driver
	 * @param source
	 * @param target
	 */
	public void toDragAndDrop(WebDriver driver, WebElement source, WebElement target) {
		Actions action = new Actions(driver);
		action.dragAndDrop(source, target).perform();
	}

	/**
	 * This method is used to handle Alert pop-up by Accepting it provided driver
	 * 
	 * @param driver
	 */
	public void toHandleAlertPopupByAccept(WebDriver driver) {
		Alert alertPopup = driver.switchTo().alert();
		alertPopup.accept();
	}

	/**
	 * This method is used to handle Alert pop-up by Dismissing it provided driver
	 * 
	 * @param driver
	 */
	public void toHandleAlertPopupByDismiss(WebDriver driver) {
		Alert alertPopup = driver.switchTo().alert();
		alertPopup.dismiss();
	}

	/**
	 * This method is used to capture message in Alert pop-up and then Accept it
	 * provided driver
	 * 
	 * @param driver
	 * @return
	 */
	public String toCaptureAlertMessageAndAccept(WebDriver driver) {
		Alert alertPopup = driver.switchTo().alert();
		String alertMessage = alertPopup.getText();
		alertPopup.accept();
		return alertMessage;
	}

	/**
	 * This method is used to take screenshot of an entire web page provided
	 * screenshot name and driver
	 * 
	 * @param driver
	 * @param screenshotname
	 * @throws IOException
	 */
	public String toTakeScreenshot(WebDriver driver, String screenshotname) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File src = new File("./errorShots/" + screenshotname + ".png");
		FileHandler.copy(temp, src);
		return src.getAbsolutePath(); //for  Extent Reports
	}

	/**
	 * This method is used to transfer driver control to window provided driver and
	 * particular window title
	 * 
	 * @param driver
	 * @param partialTitle
	 */
	public void toSwitchWindow(WebDriver driver, String partialTitle) {
		// Step-1 : Capture All session Ids
		Set<String> allIds = driver.getWindowHandles();

		// Step-2 : Traverse to every window and capture title
		for (String id : allIds) {
			String title = driver.switchTo().window(id).getTitle();

			// Step-3 : Compare the title captured with partial title given
			if (title.equals(partialTitle)) {
				break;
			}
		}
	}

	/**
	 * This method is used to get the first selected option and return the selected
	 * text in String format from a drop-down provided element
	 * 
	 * @param element
	 * @return
	 */
	public String toSelectFirstOption(WebElement element) {
		Select select = new Select(element);
		String selectedText = select.getFirstSelectedOption().getText();
		return selectedText;
	}
}
