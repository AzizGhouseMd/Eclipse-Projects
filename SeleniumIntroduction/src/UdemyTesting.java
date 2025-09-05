import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class UdemyTesting {

	public static void main(String[] args) {
	
	//System.setProperty("webdriver.chrome.driver", "C:\\Program Files\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://ultimaworks.ltimindtree.com/");
	driver.getTitle();
	driver.getCurrentUrl();
	
	
	
	
	
	}

}
