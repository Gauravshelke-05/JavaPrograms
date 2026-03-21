package s6_TestNG;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

//open application
//validate logo
//login
//logout

public class ex024_basicTestNG 
{
	WebDriver driver;
	
	@Test (priority = 1)
	void open_application()
	{
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}
	
	@Test(priority = 2)
	void validate_logo()
	{
		boolean logo = driver.findElement(By.xpath("//div[@class=\"orangehrm-login-branding\"]")).isDisplayed();
		System.out.println("Logo displaying ? : "+logo);
	}
	
	@Test (priority=3)
	void login()
	{
		driver.findElement(By.xpath("//div/input[@name=\"username\"]")).sendKeys("Admin");
		driver.findElement(By.xpath("//div/input[@name=\"password\"]")).sendKeys("admin");
		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
	}
	
	@Test(priority=4)
	void logout()
	{
		driver.quit();
	}
	
	
}
