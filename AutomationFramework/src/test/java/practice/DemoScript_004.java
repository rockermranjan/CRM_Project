package practice;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class DemoScript_004 {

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

		// Step-3 : Navigate to Organization Link
		driver.findElement(By.linkText("Organizations")).click();

		// Step-4 : Click on create Organization look up image
		driver.findElement(By.xpath("//img[@alt='Create Organization...']")).click();

		// Generate Random Numbers
		Random r = new Random();
		int randomValue = r.nextInt(1000);

		// Step-5 : Create Organization with Mandatory fields
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys("Tata Power" + randomValue);

		// Step-6 : Select "Energy" in the Industry drop-down
		WebElement industryDropdown = driver.findElement(By.xpath("//select[@name='industry']"));
		Select selectIndustryDropdown = new Select(industryDropdown);
		selectIndustryDropdown.selectByValue("Energy");

		// Step-7 : Select "Customer" in the Type drop-down
		WebElement typeDropdown = driver.findElement(By.xpath("//select[@name='accounttype']"));
		Select selectTypeDropdown = new Select(typeDropdown);
		selectTypeDropdown.selectByValue("Customer");

		// Step-8 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();

		// verify for Industry drop-down
		String industryText = selectIndustryDropdown.getFirstSelectedOption().getText();
		System.out.println(industryText);
		if (industryText.equals("Energy")) {
			System.out.println("Industry Dropdown Selection Verified : " + industryText);
		} else {
			System.out.println("Industry Dropdown Selection Failed. Selected : " + industryText);
		}

		// verify for Type drop-down
		String typeText = selectTypeDropdown.getFirstSelectedOption().getText();
		System.out.println(typeText);
		if (typeText.equals("Customer")) {
			System.out.println("Type dropdown selection verified : " + typeText);
		} else {
			System.out.println("Type dropdown selection Failed. Selected : " + typeText);
		}

		// Step-9 : Log-Out Application
		WebElement logoutIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		// to handle mouse hover action
		Actions action = new Actions(driver);
		action.moveToElement(logoutIcon).perform();

		driver.findElement(By.linkText("Sign Out")).click();

		// Step-10 : Close the Browser
		driver.quit();

	}

}
