package s3_Mouse_Actions;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Ex016_Keyboard_actions {

	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));  //Implicit wait
		driver.get("https://testautomationpractice.blogspot.com/p/playwrightpractice.html");
		driver.manage().window().maximize();
		
		WebElement field1 = driver.findElement(By.xpath("//input[@id=\"field1\"]"));
		field1.clear();
		field1.sendKeys("WELCOME");
		
		Actions act = new Actions(driver);
		
		//CTRL+A
		act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		//CTRL+C
		act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		
		//CTRL+TAB
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		
		//CTRL+V
		act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		
		
		
		
		
		
		
	}

}
