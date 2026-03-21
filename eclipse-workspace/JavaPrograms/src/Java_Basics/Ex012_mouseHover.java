package s3_Mouse_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex012_mouseHover {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));  //Implicit wait
		driver.get("https://testautomationpractice.blogspot.com/p/playwrightpractice.html");
		driver.manage().window().maximize();
		
		WebElement mh = driver.findElement(By.xpath("//button[text()='Point Me']"));
		WebElement laptop = driver.findElement(By.xpath("//a[text()='Laptops']"));
		
		Actions act = new Actions(driver);
		Thread.sleep(5000);
		
		//Hover over Desktop option
		act.moveToElement(mh).moveToElement(laptop).click().perform();
		
		
	}

}
