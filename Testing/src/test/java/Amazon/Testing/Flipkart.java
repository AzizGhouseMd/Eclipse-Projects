package Amazon.Testing;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Flipkart {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException, IOException {
		
		
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\61082745\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver1.exe");
		//ChromeOptions opt = new ChromeOptions();
		//opt.setExperimentalOption("debuggerAddress", "localhost:9888");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		
		/*driver.findElement(By.xpath("//div[@class='nav-line-1-container']/span")).click();
		driver.findElement(By.xpath("//input[@class='a-input-text a-span12 auth-autofocus auth-required-field']")).sendKeys("9110720828");
		driver.findElement(By.xpath("//input[@id='continue']")).click();
		driver.findElement(By.xpath("//input[@class='a-input-text a-span12 auth-autofocus auth-required-field']")).sendKeys("Bajjiaziz@786");
		driver.findElement(By.xpath("//input[@id='signInSubmit']")).click();*/
		
		
		WebElement searchtextbox = driver.findElement(By.xpath("//input[@placeholder='Search for Products, Brands and More']"));
		searchtextbox.sendKeys("iPhone 13");
		
		searchtextbox.sendKeys(Keys.RETURN);
		
		driver.findElement(By.xpath("//div[@class= 'col col-7-12']")).click();
		
		String parentHandle = driver.getWindowHandle();
		System.out.println("parent window - "+parentHandle);
		
		Thread.sleep(4000);
		for (String childWindowtab:driver.getWindowHandles()) {
			driver.switchTo().window(childWindowtab);
		}
	     System.out.println("Parent Window Title - " +driver.getTitle());
	     
	     WebElement html = driver.findElement(By.tagName("html"));
	     html.sendKeys(Keys.chord(Keys.CONTROL, Keys.SUBTRACT));
	     
	     
	     Thread.sleep(4000);
	    // driver.findElement(By.xpath("//li[@class='col col-6-12']/button")).click();
	     Thread.sleep(4000);
	     for (String childWindowtab:driver.getWindowHandles()) 
	     {
	    	 	driver.switchTo().window(parentHandle);
	     }	
	     
	     driver.findElement(By.xpath("//input[@title='Search for products, brands and more']")).clear();
	     WebElement searchbox1 = driver.findElement(By.xpath("//input[@title='Search for products, brands and more']"));
			searchbox1.sendKeys("Samsung S23 Ultra");
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			
		driver.findElement(By.xpath("//div[contains(.,'SAMSUNG Galaxy S23 Ultra 5G (Cream, 256 GB)']")).click();
		
		Thread.sleep(4000);
		for (String childWindowtab:driver.getWindowHandles()) {
			driver.switchTo().window(childWindowtab);
		}
	     System.out.println("Parent Window Title - " +driver.getTitle());
	 
	     Thread.sleep(4000);
	     driver.findElement(By.xpath("/html/body/div[2]/div/div[5]/div[3]/div[1]/div[3]/div/div[1]/div/div[1]/div/div/div[2]/div/div[2]/div/form/div/div/div[36]/div[1]/span/span/span/input")).click();
	     Thread.sleep(4000);
	     for (String childWindowtab:driver.getWindowHandles()) 
	     {
	    	 	driver.switchTo().window(parentHandle);
	     }	
	     
	     driver.findElement(By.id("nav-cart-count-container")).click();
	   //  driver.findElement(By.xpath("//span[@class='a-button a-button-normal a-button-span12 a-button-primary']")).click();
	     
		File screenshotFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotFile, new File("C:\\Users\\61082745\\Desktop\\ScreenShot.png"));
		
		System.out.println("ScreenShot taken");
		
		
		
		
	}
		
	
}
