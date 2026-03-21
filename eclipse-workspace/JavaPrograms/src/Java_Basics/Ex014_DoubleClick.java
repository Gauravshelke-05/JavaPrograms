package s3_Mouse_Actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex014_DoubleClick {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));  //Implicit wait
		driver.get("https://testautomationpractice.blogspot.com/p/playwrightpractice.html");
		driver.manage().window().maximize();
		
		WebElement field1 = driver.findElement(By.xpath("//input[@id=\"field1\"]"));
		field1.clear();
		field1.sendKeys("WELCOME");
		String field11=field1.getAttribute("value");
		WebElement dbclick = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		
		Actions act = new Actions(driver);
		act.doubleClick(dbclick).perform();
		//Thread.sleep(3000);
		
		WebElement field2 = driver.findElement(By.xpath("//input[@id=\"field2\"]"));
		String f2text = field2.getAttribute("value");
		System.out.println(f2text);
		System.out.println("is text equals:" + f2text.equals(field11));
		
	}

}
