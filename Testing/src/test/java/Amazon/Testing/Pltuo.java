package Amazon.Testing;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Pltuo {
	


	public static void main(String[] args) throws InterruptedException 
	{
		
		//System.setProperty("webdriver.chrome.driver","C:\\Program Files\\chromedriver.exe");
		
		//To run in already opended browser
		System.setProperty("webdriver.chrome.driver","C:\\Program Files\\chromedriver.exe");
		
		/*ChromeOptions opt = new ChromeOptions();
		opt.setExperimentalOption("debuggerAddress", "localhost:9988");*/
		
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		
		driver.get("https://pluto.tv/");
		
		//Redirect to on demand Page.
		
		//Click on the profile Icon
		driver.findElement(By.xpath("//div[@id='root']/div/div/div/header/button[2]")).click();
		//Will tap on Sign in Button in profile
		driver.findElement(By.xpath("//span[contains(.,'Sign In')]")).click();
		
		//sign in page opened and will enter email and password
		driver.findElement(By.id("userIdentity")).sendKeys("chichaji@gmail.com");
		
		driver.findElement(By.id("password")).sendKeys("111111");
		
		driver.findElement(By.xpath("//button[contains(.,'Sign In')]")).click();
		
		System.out.println("Signed In");
		
		driver.findElement(By.linkText("On Demand")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[contains(.,'Continue Watching')]")).click();
		
		driver.findElement(By.xpath("//img[@width='145' or height='200']")).click();
		
		System.out.println(driver.getTitle());
	
		 WebElement modalContainer = driver.findElement(By.xpath("//div[@id='overlay-container']/div/div/div"));
		 
		// System.out.println("Fetching modal body content and asserting it");
		 
		 WebElement modalContentBody = modalContainer.findElement(By.xpath("//div[@id='overlay-container']/div/div/div/section"));
		 
		 
		 WebElement Popup = driver.findElement(By.xpath("//div[@id='overlay-container']/div/div/div/header/button"));
		 
		 Thread.sleep(2000);
		 Popup.click();
		
		 
		// System.out.println("Clicking modal the watch from start button");
		 
//		 WebElement ele = driver.findElement(By.xpath("//div[@id='overlay-container']/div/div/div/section/div/div[1]/div[3]/div/div[1]/div[2]/a"));
//		 JavascriptExecutor executor = (JavascriptExecutor)driver;
//		 executor.executeScript("arguments[0].click();", ele);
//		 
//		 System.out.println("Content is watching from start");
	
	//	 driver.findElement(By.xpath("")).click();
		// driver.navigate().back();
		// System.out.println("Expanded mode is exited.");
	
				
		
		
		

	}

}

