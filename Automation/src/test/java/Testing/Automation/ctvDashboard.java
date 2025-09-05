package Testing.Automation;

import java.time.Duration;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ctvDashboard {
		
	
	public static void main(String[] args) {
		System.setProperty("webdriver.edge.driver","C:\\Users\\61082745\\Downloads\\edgedriver_win64\\msedgedriver.exe");
		WebDriver driver=new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		//driver.get("https://ctv-dashboard.plutostaging.tv/");
		
	//	driver.findElement(By.xpath("//*[@id=\"root\"]/div/div[1]/div/div/div[2]/button")).click();
		
		 try {
	            // Open the target URL
	            driver.get("https://ctv-dashboard.plutostaging.tv/"); // Replace with your URL

	            // Click a button to trigger the floating window
	            WebElement triggerButton = driver.findElement(By.xpath("(//p[@type='p'])[2]")); // Replace with your button's ID
	            triggerButton.click();

	            
	            // Wait for the floating window to appear
	            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	            WebElement modalWindow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("identifierId"))); // Replace with your modal's ID
	            
	            String originalWindow = driver.getWindowHandle();
	            Set<String> allWindows = driver.getWindowHandles();
	            
	            for (String windowHandle : allWindows) {
	                if (!windowHandle.equals(originalWindow)) {
	                    driver.switchTo().window(windowHandle);
	                    break;
	                }
	            }
	            
	            // Interact with elements inside the floating window
	            WebElement modalButton = modalWindow.findElement(By.id("modal-button")); // Replace with your modal button's ID
	            modalButton.click();

	            // Optionally, wait to see the result of the button click
	            Thread.sleep(2000); // Just for demonstration; adjust as necessary

	           

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	

	}
}
