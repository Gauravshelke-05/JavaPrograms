package s4_JavaScript_Executer;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex019_screenshot {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(2000);
	/*	
		
		//Take full page screenshot
		TakesScreenshot ss= (TakesScreenshot) driver;
		File sourcefile = ss.getScreenshotAs(OutputType.FILE);
		//File targetfile = new File("C:\\workspaces\\GRS1\\seleniumproject\\screenshots\\file1.png");
		File targetfile = new File(System.getProperty("user.dir")+"\\screenshots\\file1.png");
		sourcefile.renameTo(targetfile);  //copy sourcefile to targetfile
		
		*/
		
		//Take particular element screenshot
		WebElement login = driver.findElement(By.xpath("//div[@class=\"orangehrm-login-error\"]"));
		File sourcefile = login.getScreenshotAs(OutputType.FILE);
		File targetfile = new File(System.getProperty("user.dir")+"\\screenshots\\file2.png");
		sourcefile.renameTo(targetfile);  
		
		driver.close();
		
	}

}
