package s1_seleniumproject;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex001_openbrowser {
	public static void main(String[] args) {
		System.out.println("loading....");
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/");
		driver.manage().window().maximize();
		
		String ttl =  driver.getTitle();
		System.out.println(ttl);
		
		boolean islogodisplaying= driver.findElement(By.xpath("(//a[@class='navbar-brand nav-logo'])[1]")).isDisplayed();
		System.out.println(islogodisplaying);
		
		
		if (ttl.equals("Human Resources Management Software | HRMS | OrangeHRM"))
		{
			System.out.println("Title is same, Passed.");
		} else
		{
			System.out.println("Title is different, Failed.");
		}
		
		
		
		
		driver.close();
	}

}
