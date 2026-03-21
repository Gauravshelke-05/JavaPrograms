package s3_Mouse_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex013_contextClick 
{
public static void main(String[] args) 
{
	WebDriver driver = new ChromeDriver();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));  //Implicit wait
	driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
	driver.manage().window().maximize();
	
	WebElement rightclick=driver.findElement(By.xpath("//span[text()='right click me']"));
	
	Actions act = new Actions(driver);
	act.contextClick(rightclick).perform();
	
	driver.findElement(By.xpath("//li/span[text()='Copy']")).click();
	driver.switchTo().alert().accept();
	
}
}
