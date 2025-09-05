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
import org.openqa.selenium.interactions.Actions;

public class SignIn {

	public static void main(String[] args) throws InterruptedException, IOException {
		System.setProperty("webdriver.chrome.driver","C:\\Program Files\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//div[@class='nav-line-1-container']/span")).click();
		driver.findElement(By.xpath("//input[@class='a-input-text a-span12 auth-autofocus auth-required-field']")).sendKeys("9110720828");
		driver.findElement(By.xpath("//input[@id='continue']")).click();
		driver.findElement(By.xpath("//input[@class='a-input-text a-span12 auth-autofocus auth-required-field']")).sendKeys("bajjiaziz786");
		driver.findElement(By.xpath("//input[@id='signInSubmit']")).click();
		WebElement searchtextbox = driver.findElement(By.id("twotabsearchtextbox"));
		searchtextbox.sendKeys("REFRIGERATOR");
		driver.findElement(By.xpath("//span[@id='nav-search-submit-text']/input")).click();
        driver.findElement(By.xpath("//a[@class= 'a-link-normal s-underline-text s-underline-link-text s-link-style a-text-normal']")).click();
		
		String parentHandle = driver.getWindowHandle();
		System.out.println("parent window - "+parentHandle);
		
		Thread.sleep(4000);
		for (String childWindowtab:driver.getWindowHandles()) {
			driver.switchTo().window(childWindowtab);
		}
	     System.out.println("Parent Window Title - " +driver.getTitle());
	 
	     Thread.sleep(4000);
	     driver.findElement(By.xpath("//input[@name='submit.add-to-cart']")).click();
	     Thread.sleep(4000);
	     for (String childWindowtab:driver.getWindowHandles()) 
	     {
	    	 	driver.switchTo().window(parentHandle);
	     }	
	     
	     driver.findElement(By.id("twotabsearchtextbox")).clear();
	     WebElement searchbox1 = driver.findElement(By.id("twotabsearchtextbox"));
			searchbox1.sendKeys("WASHING MACHINE");
			driver.findElement(By.id("nav-search-submit-button")).click();
			
			
		driver.findElement(By.xpath("//a[@class= 'a-link-normal s-underline-text s-underline-link-text s-link-style a-text-normal']")).click();
		
		Thread.sleep(4000);
		for (String childWindowtab:driver.getWindowHandles()) {
			driver.switchTo().window(childWindowtab);
		}
	     System.out.println("Parent Window Title - " +driver.getTitle());
	 
	     Thread.sleep(4000);
	     driver.findElement(By.id("add-to-cart-button")).click();
	     driver.findElement(By.xpath("//span[@class='a-button a-button-primary attach-primary-button attach-button-large attach-checkout-button']")).click();
	   
	     
	     
	     
		File screenshotFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotFile, new File(".//Screenshots/CartItems.png"));
	}

}