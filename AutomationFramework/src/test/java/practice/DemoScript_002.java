package practice;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoScript_002 {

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
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys("Marvel Studios"+randomValue);

		// Step-6 : Save And Verify
		driver.findElement(By.xpath("(//input[@type='button'])[1]")).click();
		String organizationNameDisplayed = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();

		if (organizationNameDisplayed.contains("Marvel Studios"+randomValue)) {
			System.out.println(organizationNameDisplayed + "-----Passed");
		} else {
			System.out.println(organizationNameDisplayed + "-----Failed");
		}

		// Step-7 : Log-Out Application
		WebElement logoutIcon = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));

		// to handle mouse hover action
		Actions action = new Actions(driver);
		action.moveToElement(logoutIcon).perform();

		driver.findElement(By.linkText("Sign Out")).click();

		// Step-8 : Close the Browser
		driver.quit();

	}

}
