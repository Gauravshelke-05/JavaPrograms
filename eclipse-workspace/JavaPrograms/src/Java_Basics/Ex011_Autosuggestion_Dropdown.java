package s2_Dropdowns;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex011_Autosuggestion_Dropdown {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver .get("https://www.google.com");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//textarea[@name=\"q\"]")).sendKeys("test");
		Thread.sleep(5000);
		
		List<WebElement> options = driver.findElements(By.xpath("//ul[@role=\"listbox\"]/li"));
		System.out.println(options.size());
		
		for(WebElement option : options)
		{
		    System.out.println(option.getText());
		    System.out.println("-----------------");

		    if(option.getText().equalsIgnoreCase("test speed")) {
		        option.click();
		        break;
		    }
		}
	
		
		/*
		for(int i=0;i<options.size();i++)
		{
			System.out.println(options.get(i).getText());
			System.out.println("-----------------");
			if(options.get(i).getText().equals("test speed"))
			{
				options.get(i).click();
			}
		}
		*/
	driver.close();
	}
	
}


