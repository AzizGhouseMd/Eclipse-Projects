package Amazon.Testing;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class runTestOnSameBrowser {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver","C:\\Program Files\\chromedriver.exe");
		
		//To run in already opended browser
		ChromeOptions opt = new ChromeOptions();
		opt.setExperimentalOption("debuggerAddress", "localhost:9988");
		
		
		
		WebDriver driver=new ChromeDriver(opt);
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		
		driver.findElement(By.xpath("//div[@class='nav-line-1-container']/span")).click();
		driver.findElement(By.xpath("//input[@class='a-input-text a-span12 auth-autofocus auth-required-field']")).sendKeys("9110720828");
		driver.findElement(By.xpath("//input[@id='continue']")).click();
		driver.findElement(By.xpath("//input[@class='a-input-text a-span12 auth-autofocus auth-required-field']")).sendKeys("Bajjiaziz@786");
		driver.findElement(By.xpath("//input[@id='signInSubmit']")).click();
		
		
		WebElement searchtextbox = driver.findElement(By.id("twotabsearchtextbox"));
		searchtextbox.sendKeys("iPhone 13");
		driver.findElement(By.id("nav-search-submit-button")).click();
		
		driver.findElement(By.xpath("//a[@class= 'a-link-normal s-underline-text s-underline-link-text s-link-style a-text-normal']")).click();
		
		String parentHandle = driver.getWindowHandle();
		System.out.println("parent window - "+parentHandle);
		
		Thread.sleep(4000);
		for (String childWindowtab:driver.getWindowHandles()) {
			driver.switchTo().window(childWindowtab);
		}
	     System.out.println("Parent Window Title - " +driver.getTitle());
	 
	     Thread.sleep(4000);
	     driver.findElement(By.xpath(" ")).click();
	     Thread.sleep(4000);
	     for (String childWindowtab:driver.getWindowHandles()) 
	     {
	    	 	driver.switchTo().window(parentHandle);
	     }	
	     
	     driver.findElement(By.id("twotabsearchtextbox")).clear();
	     WebElement searchbox1 = driver.findElement(By.id("twotabsearchtextbox"));
			searchbox1.sendKeys("Samsung S23 Ultra");
			driver.findElement(By.id("nav-search-submit-button")).click();
			
			
		driver.findElement(By.xpath("//a[@class= 'a-link-normal s-underline-text s-underline-link-text s-link-style a-text-normal']")).click();
		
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
