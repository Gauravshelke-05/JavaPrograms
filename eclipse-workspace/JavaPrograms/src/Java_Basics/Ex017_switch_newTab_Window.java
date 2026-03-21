package s1_seleniumproject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex017_switch_newTab_Window {

	public static void main(String[] args) throws InterruptedException
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(10000);
		
		
	//	driver.switchTo().newWindow(WindowType.WINDOW);  //open URL in new window
		driver.switchTo().newWindow(WindowType.TAB);  // open URL in new tab
		driver.get("https://demo.opencart.com/");
		
		
		
	}

}
