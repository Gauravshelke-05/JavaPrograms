package s2_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Ex010_Select_Dropdown {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpcountryid = driver.findElement(By.xpath("//select[@id=\"country\"]"));
		Select drpcountry = new Select(drpcountryid);
		
		drpcountry.selectByVisibleText("France");
		Thread.sleep(5000);
		drpcountry.selectByIndex(0)	;
		Thread.sleep(5000);
		drpcountry.selectByValue("india");
		Thread.sleep(5000);

		List<WebElement> noOfOptions = drpcountry.getOptions();
		System.out.println("No of countrys : " + noOfOptions.size());
		
		//for loop
		for (WebElement options : noOfOptions) 
		{
			System.out.println(options.getText());
		}
		
		System.out.println("-------------------");
		
		//Enhance for loop
		for (int i=0; i<noOfOptions.size();i++)
		{
			System.out.println(noOfOptions.get(i).getText());
		}
		driver.close();
	}

}
