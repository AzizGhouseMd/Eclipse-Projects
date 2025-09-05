package EasyBuy;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class BuyingABook {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.edge.driver","C:\\Program Files\\msedgedriver1.exe");
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(20,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		
		WebElement Dropdown = driver.findElement(By.xpath("//select[@aria-label='Select a category for search']"));
		
		Thread.sleep(2000);
		Select select = new Select(Dropdown);
		
		select.selectByVisibleText("Books");
		//searching for harrypotter
		WebElement Search = driver.findElement(By.xpath("//input[@aria-label='Search for anything']"));
		Search.sendKeys("harrypotter");
		//search button
		driver.findElement(By.xpath("//input[@class='btn btn-prim gh-spr']")).click();
		//radio button
		driver.findElement(By.xpath("//*[@id='s0-51-12-0-1-2-6-0-6[3]']/li[1]/div/a/div/span/input")).click();
		
		
		driver.findElement(By.xpath("//*[@id='s0-51-12-5-5[0]']/div[2]/div[1]/div/ul/li[2]/a/span")).click();
		
		driver.findElement(By.xpath("//*[@id='srp-river-results']/ul/li[2]/div/div[2]/a/h3")).click();
		Thread.sleep(4000);
		Set<String> ParentWindow = driver.getWindowHandles();
		System.out.println(ParentWindow);
		
			Iterator<String> iterator = ParentWindow.iterator();
			String Pwindow = iterator.next(); 
			String Cwindow = iterator.next();
		
		driver.switchTo().window(Cwindow);
		
		System.out.println(Cwindow);
		
		driver.findElement(By.xpath("//a[@id='isCartBtn_btn']")).click();
		
		driver.switchTo().window(Pwindow);
		
		
		driver.findElement(By.xpath("//*[@id='srp-river-results']/ul/li[3]/div/div[2]/a/h3")).click();
		
		
		
		

	}

}
