package SeleniumPractice;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class GetWindowhandlAmazonExample {
	
	public static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		String  parentWindow = driver.getWindowHandle();
		System.out.println("Parent Window Id : " + parentWindow);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(30));
		WebElement amazonpay = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Amazon Pay']")));
		amazonpay.click();
		
		Set<String> windows = driver.getWindowHandles();
		
		for(String window : windows) {

			if(!window.equals(parentWindow)) {

				driver.switchTo().window(window);

				System.out.println("Child Title :" + driver.getTitle());

				driver.close();
			}
		}

		driver.switchTo().window(parentWindow);
		System.out.println("Parent Title : " +driver.getTitle());
		driver.quit();

	}

}
