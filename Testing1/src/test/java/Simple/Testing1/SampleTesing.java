package Simple.Testing1;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SampleTesing 
{

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver", "c:\\Program Files\\msedgedriver1.exe");
		WebDriver driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://ultimaworks.ltimindtree.com/home");
		
		driver.findElement(By.xpath("//*[@id=\"workspaceCard\"]/div[1]/ngx-simplebar/div[1]/div[2]/div/div/div/div/div/div[3]/div")).click();
		
		
		Set<String> windowhandles = driver.getWindowHandles();
		System.out.println(windowhandles);
		
		for (String handle : windowhandles) {
			
			System.out.println(handle);
			//String childwindow = driver.switchTo().window(handle).getTitle();
			//System.out.println(childwindow);
		}
		
	/*	Iterator<String> iterator = windowhandles.iterator();
		String parentwindow = iterator.next();
		System.out.println(parentwindow + "  Parent window : " +driver.getTitle());
		String childwindow = iterator.next();
		System.out.println(childwindow + "Child window : " + driver.getTitle());
		driver.switchTo().window(childwindow);*/
		
		//driver.findElement(By.xpath("//*[@id=\"x431d51bddbcb5d50273e0d1ed3961969\"]/div/table/tbody/tr[2]/td[2]")).click();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	
	//driver.findElement(By.xpath("//*[@id=\"x431d51bddbcb5d50273e0d1ed3961969\"]/div/table/tbody/tr[2]/td[2]")).click();
		
		
		
		
		
	
	}
	
}

