package GmailSignUp;

import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SignUp {

	public static void main(String[] args) {
		//chrome driver setup
		System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driver.manage().window().maximize();
		driver.get("https://accounts.google.com/SignUp");
		
		
		WebElement firstNameTextBox = driver.findElement(By.name("firstName"));
		WebElement lastNameTextBox = driver.findElement(By.name("lastName"));
		WebElement emailAddressTextBox = driver.findElement(By.name("Username"));
		WebElement PasswordTextBox = driver.findElement(By.name("Passwd"));
		WebElement ConfirmPasswordTextBox = driver.findElement(By.name("ConfirmPasswd"));
		
		//random
				Random r =  new Random();
				int randomInt = r.nextInt(1000);
				
				
				String firstName = "firstName" + randomInt;
				String lastName = "lastName" + randomInt;
				String Username = "Username";
				
			
				firstNameTextBox.sendKeys(firstName);
				lastNameTextBox.sendKeys(lastName);
				PasswordTextBox.sendKeys("Gmail@123");
				ConfirmPasswordTextBox.sendKeys("Gmail@123");
				emailAddressTextBox.sendKeys(Username);
	
		
		
		
		/*edge driver setup
		System.setProperty("webdriver.edge.driver", "C:\\Program Files\\msedgedriver.exe");
		WebDriver driveredge = new EdgeDriver();
		driveredge.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		driveredge.manage().window().maximize();
		driveredge.get("https://accounts.google.com/SignUp");
		

		WebElement firstNameTextBox1 = driveredge.findElement(By.name("firstName"));
		WebElement lastNameTextBox1 = driveredge.findElement(By.name("lastName"));
		WebElement emailAddressTextBox1 = driveredge.findElement(By.name("Username"));
		WebElement PasswordTextBox1 = driveredge.findElement(By.name("Passwd"));
		WebElement ConfirmPasswordTextBox1 = driveredge.findElement(By.name("ConfirmPasswd"));
		
		//random
				Random ran =  new Random();
				
				String firstName1 = "firstName" + ran.nextInt();
				String lastName1 = "lastName" + ran.nextInt();
				String Username1 = "Username" + ran.nextInt()+ "@gmail.com";
				
			
				firstNameTextBox1.sendKeys(firstName1);
				lastNameTextBox1.sendKeys(lastName);
				PasswordTextBox1.sendKeys("Gmail@123");
				ConfirmPasswordTextBox1.sendKeys("Gmail@123");
				emailAddressTextBox1.sendKeys(Username);*/

	}

	
}
