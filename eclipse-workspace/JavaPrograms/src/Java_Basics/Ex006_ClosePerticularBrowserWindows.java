package s1_seleniumproject;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex006_ClosePerticularBrowserWindows
{
	public static void main(String[] args) 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000);");
		
		driver.findElement(By.xpath("//a[@href=\"http://www.orangehrm.com\"]")).click();

		Set<String> windowIDs = driver.getWindowHandles();
		
		for (String winid : windowIDs) 
		{
			String Title=driver.switchTo().window(winid).getTitle();
			System.out.println(Title);
			
			if (Title.equals("OrangeHRM"))  // window 1 is closed only
			{
				driver.close();
			}
		}
	}
}
