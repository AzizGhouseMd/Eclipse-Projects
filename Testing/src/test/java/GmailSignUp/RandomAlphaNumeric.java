package GmailSignUp;

import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class RandomAlphaNumeric{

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
				String ranStr= RandomStringUtils.randomAlphabetic(6);
				String ranStr1= RandomStringUtils.randomAlphabetic(7);
				String ranString = RandomStringUtils.randomAlphabetic(9);
				String ranNum = RandomStringUtils.randomNumeric(2);
				String ranNum1 = RandomStringUtils.randomNumeric(4);
					
				String firstName = ranStr + ranNum;
				String lastName = ranStr1 + ranNum1;
				String Username = ranString+ranNum;
				
			
				firstNameTextBox.sendKeys(firstName);
				lastNameTextBox.sendKeys(lastName);
				PasswordTextBox.sendKeys("Gmail@123");
				ConfirmPasswordTextBox.sendKeys("Gmail@123");
				emailAddressTextBox.sendKeys(Username);
	
		
		
		
		//edge driver setup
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
		String rStr= RandomStringUtils.randomAlphabetic(6);
		String rStr1= RandomStringUtils.randomAlphabetic(7);
		String rString = RandomStringUtils.randomAlphabetic(9);
		String rNum = RandomStringUtils.randomNumeric(2);
		String rNum1 = RandomStringUtils.randomNumeric(4);
		
				String firstName1 = rStr + rNum;
				String lastName1 = rStr1 + rNum1;
				String Username1 = rString+rNum1;
				
			
				firstNameTextBox1.sendKeys(firstName1);
				lastNameTextBox1.sendKeys(lastName);
				PasswordTextBox1.sendKeys("Gmail@123");
				ConfirmPasswordTextBox1.sendKeys("Gmail@123");
				emailAddressTextBox1.sendKeys(Username);

	}

	
}
