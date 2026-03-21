package s1_seleniumproject;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex005_WindowHandleing {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000);");
		Thread.sleep(10000);

		driver.findElement(By.xpath("//a[@href=\"http://www.orangehrm.com\"]")).click();
		Thread.sleep(10000);

		Set<String> windowIDs = driver.getWindowHandles();
		
		//Approach 1
		List<String> windowclass = new ArrayList(windowIDs);
		
		String paranetID = windowclass.get(0);
		String childID = windowclass.get(1);
		
		//switch to child window
		driver.switchTo().window(childID);
		System.out.println(driver.getTitle());
		
		//switch to parent windows
		driver.switchTo().window(paranetID);
		System.out.println(driver.getTitle());
		driver.quit();

	}
}
