package Irctc;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ListOfTrainName {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Program Files\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		driver.get(" https://www.irctc.co.in/nget/train-search");
		
		driver.findElement(By.xpath("//button[text()='OK']")).click();

		
		WebElement Search =driver.findElement(By.xpath("//p-autocomplete[@aria-label='Enter From station. Input is Mandatory.']/span/input "));
		Search.sendKeys("VISAKHAPATNAM - VSKP");
		Thread.sleep(1000);
		Search.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		Search.sendKeys(Keys.TAB);
		Thread.sleep(1000);
		
		WebElement to = driver.findElement(By.xpath("//p-autocomplete[@aria-label='Enter To station. Input is Mandatory.']/span/input"));
		to.sendKeys("KSR BENGALURU - SBC");
		Thread.sleep(1000);
		to.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(1000);
		to.sendKeys(Keys.TAB);
		Thread.sleep(1000);
		
		WebElement date = driver.findElement(By.xpath("//a[text()='15']"));
		date.click();
		
		Thread.sleep(1000);
		
		
		driver.findElement(By.xpath("//button[text()='Search']")).click();
		
		Thread.sleep(2000);
		
		
		
		WebDriverWait wait = new WebDriverWait(driver,20);
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div/app-train-avl-enq")));
		
		List<WebElement> Train = driver.findElements(By.xpath("//div[1]/app-train-avl-enq"));
		
		ArrayList<String> TrainDetails = new ArrayList<>();
		
		for (int i=0;i<Train.size();i++) {
			String TrainName = Train.get(i).findElement(By.xpath(".//div/div/div/strong")).getText();
			
			String DeptTime = Train.get(i).findElement(By.xpath(".//div/div[3]/div/span/strong")).getText();
			
			String ArrivalTime = Train.get(i).findElement(By.xpath(".//div/div[3]/div[2]/span[2]/strong")).getText();
			
			
			//to refresh
			driver.findElement(By.xpath("//div[1]/app-train-avl-enq/div[1]/div[5]/div[1]/table/tr/td/div/div[2]")).click();
			
			String Tier = Train.get(i).findElement(By.xpath(".//div[1]/div[7]/div[1]/p-tabmenu/div/ul/li/a/div/div/strong/span[text()='AC 3 Tier (3A)']")).getText();
			
			String Avalability = Train.get(i).findElement(By.xpath(".//div[1]/div[7]/div[1]/div[3]/table/tr/td[2]/div/div[2]/strong")).getText();
			
			driver.findElement(By.xpath("//div[1]/div[7]/div[1]/p-tabmenu/div/ul/li/a/div/div/strong/span[text()='AC 3 Tier (3A)']")).click();
			
			String Price = Train.get(i).findElement(By.xpath(".//div[2]/div/span/span[2]/strong")).getText();
			
			
			System.out.println("\n"+"Train name :"+TrainName+"\n"+"DepatureTime :"+DeptTime+"\n"+"ArrivalTime :"+ArrivalTime+"\n"+"Train Tier :"+Tier+"\n"+"TrainAvalability :"+Avalability+"\n"+"TicketPrice :"+Price);
			
		}
		
		    
		 }
	
	}

	
	











