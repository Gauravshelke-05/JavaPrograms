package s1_seleniumproject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex009_Frames {

	public static void main(String[] args)
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//Switch to Frame 1
		WebElement frame1=driver.findElement(By.xpath("//frame[@src=\"frame_1.html\"]"));
		driver.switchTo().frame(frame1);
		
		driver.findElement(By.xpath("//input[@name=\"mytext1\"]")).sendKeys("Welcome");
		
		//Back to main page
		driver.switchTo().defaultContent();
		
		//switch to frame 2
		WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);
		driver.findElement(By.xpath("//input[@name=\"mytext2\"]")).sendKeys("Welcome");

		//Back to main page
		driver.switchTo().defaultContent();
				
		//switch to frame 3
		WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);
		driver.findElement(By.xpath("//input[@name=\"mytext3\"]")).sendKeys("Welcome");

		//switch to frame inside frame 3
		driver.switchTo().frame(0);
		driver.findElement(By.xpath("//div[@id='i6']//div[@class=\"AB7Lab Id5V1\"]")).click();
		
		driver.switchTo().defaultContent();
		driver.close();
		
	}

}
