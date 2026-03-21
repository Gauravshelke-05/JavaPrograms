package s1_seleniumproject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Ex008_Handle_Alerts_using_ExplicitWaits {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Normal Alerts
		driver.findElement(By.xpath("//button[@id=\"alertBtn\"]")).click();
		Thread.sleep(5000);
		
		//Handle Alert using Explicit wait
		Alert normalAlert = wait.until(ExpectedConditions.alertIsPresent());
		System.out.println(normalAlert.getText());
		normalAlert.accept();
		
		driver.close();
	}

}
