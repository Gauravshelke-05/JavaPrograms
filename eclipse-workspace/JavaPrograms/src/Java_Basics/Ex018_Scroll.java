package s4_JavaScript_Executer;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ex018_Scroll {

	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/#");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		//scroll by pixels
		js.executeScript("window.scrollBy(0,1000);");
		System.out.println(js.executeScript("return window.pageYOffset;")); //1000
		
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,-1000);");
		System.out.println(js.executeScript("return window.pageXOffset;")); //0
		
		//scroll the page till the element is visible
		WebElement ele = driver.findElement(By.xpath("//h2[text()='Upload Files']"));
		js.executeScript("arguments[0].scrollIntoView();",ele);
		System.out.println(js.executeScript("return window.pageYOffset;")); //1694
		Thread.sleep(1000);
		
		//scroll the page till the end of the page
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));
		Thread.sleep(1000);
		
		//scrolling upto original position
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
	}

}
