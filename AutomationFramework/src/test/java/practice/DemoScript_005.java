package practice;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoScript_005 {

	public static void main(String[] args) {

		// Step-1 : Launch Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));

		// Step-2 : Login to Application with Valid credentials
		driver.get("http://localhost:8888/");
		driver.findElement(By.xpath("//input[@name='user_name']")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();

		// Step-3 : Navigate to Contacts Link
		driver.findElement(By.linkText("Contacts")).click();

		// Step-4 : Click on create Contact look up image
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();

		// Step-5 : Create contact with Mandatory fields
		driver.findElement(By.name("lastname")).sendKeys("Ashish Kumar");

		// Step-6 : Select the Organization from the Organization look up image
		driver.findElement(By.xpath("//img[contains(@onclick,'return window.open')]")).click();

		String parentId = driver.getWindowHandle();

		Set<String> allIds = driver.getWindowHandles();
		allIds.remove(parentId);

		for (String childId : allIds) {
			driver.switchTo().window(childId);
		}

		driver.findElement(By.linkText("NHPC")).click();

		driver.switchTo().window(parentId);

		// Step-7 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();

		String nameDisplayed = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();

		if (nameDisplayed.contains("Ashish Kumar")) {
			System.out.println(nameDisplayed + "-----Passed");
		} else {
			System.out.println(nameDisplayed + "-----Failed");
		}

		String organizationNameDisplayed = driver.findElement(By.id("mouseArea_Organization Name")).getText();

		if (organizationNameDisplayed.contains("NHPC")) {
			System.out.println(organizationNameDisplayed + "-----Verified");
		} else {
			System.out.println(organizationNameDisplayed + "-----Failed");
		}

		// Step-8 : Log-Out Application
		WebElement logoutIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		// to handle mouse hover action
		Actions action = new Actions(driver);
		action.moveToElement(logoutIcon).perform();

		driver.findElement(By.linkText("Sign Out")).click();

		// Step-9 : Close the Browser
		driver.quit();

	}

}
