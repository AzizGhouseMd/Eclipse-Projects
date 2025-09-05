package Amazon.Testing;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dockedMode {

	public static void main(String[] args) throws InterruptedException {
		
				System.setProperty("webdriver.chrome.driver","C:\\Program Files\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
				driver.manage().window().maximize();
				driver.get("https://pluto.tv/");
				System.out.println("Pluto TV Opened");
				
//				JavascriptExecutor executor = (JavascriptExecutor)driver;
//				
//				WebElement ele = driver.findElement(By.xpath("//span[text()='Movies']"));
//				
//				executor.executeScript("arguments[0].scrollIntoView();", ele);
//				
//				ele.click();
				
				
				
				driver.findElement(By.xpath("//span[text()='Guide']")).click();
				
				JavascriptExecutor executor = (JavascriptExecutor)driver;
				
				WebElement ele = driver.findElement(By.xpath("//span[text()='Movies']"));
				
				executor.executeScript("arguments[0].scrollIntoView();", ele);
				
				ele.click();
				
//				driver.findElement(By.xpath("//div[@id='root']/div/div/div/main/div[2]/div/div[2]/section/div[3]/div/div[2]/div/div[6]/span/span/div[1]/a/div[2]")).click();
//				
		       driver.findElement(By.xpath("(//button[@type='button'])[4]")).click();
				
				
				
		

	}

}
