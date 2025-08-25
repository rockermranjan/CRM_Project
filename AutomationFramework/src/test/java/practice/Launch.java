package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Launch {
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		//step2
		driver.get("http://localhost:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("password");
		driver.findElement(By.id("submitButton")).click();
		
		//step3
		driver.findElement(By.linkText("Contacts")).click();
		
		//Step4
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		//step5
		driver.findElement(By.name("lastname")).sendKeys("Sumit");
		
		driver.findElement(By.xpath("(//input[@title='Save [Alt+S]'])[1]")).click();
		
		String lastname = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		
		if(lastname.contains("Sumit")) {
			System.out.println("passed");
		
		}else {
			System.out.println("fail");
		}
		
		WebElement administrator = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		
		Actions action = new Actions(driver);
		action.moveToElement(administrator);
		
		
		driver.findElement(By.linkText("Sign Out")).click();
		
		
	}

}
