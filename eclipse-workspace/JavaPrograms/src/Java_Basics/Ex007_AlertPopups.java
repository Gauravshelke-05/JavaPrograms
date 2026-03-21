package s1_seleniumproject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex007_AlertPopups {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//Normal Alerts
		driver.findElement(By.xpath("//button[@id=\"alertBtn\"]")).click();
		Thread.sleep(5000);
		
		Alert normalAlert = driver.switchTo().alert();
		System.out.println(normalAlert.getText());
		normalAlert.accept();
		
		//Confirmation Alert
		driver.navigate().refresh();
		driver.findElement(By.xpath("//button[@id=\"confirmBtn\"]")).click();
		Thread.sleep(5000);
		Alert ConfirmAlert=driver.switchTo().alert();
		//ConfirmAlert.accept();
		ConfirmAlert.dismiss();
		
		//Prompt alert - Input Box
		driver.navigate().refresh();
		driver.findElement(By.xpath("//button[@id=\"promptBtn\"]")).click();
		Thread.sleep(5000);
		Alert PromptAlert=driver.switchTo().alert();
		PromptAlert.sendKeys("Gaurav");
		PromptAlert.accept();
		
		driver.close();
	}

}
