package WaitDemo;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ExplicitWaitExample {
	
	public static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
    	driver.get("http://upstaging.upfcerp.com/");
		driver.manage().window().maximize();
		
	//	WebElement txtusername = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id= 'R_txtLogin']")));
		//txtusername.sendKeys("transcend");
		
		driver.findElement(By.xpath("//input[@id= 'R_txtLogin'] ")).sendKeys("transcend");
		
		WebElement txtpassword = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id= 'R_txtPass']")));
		txtpassword.sendKeys("Tipl@2019");
		
		WebElement loginbtn = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='btnLogin']")));
		loginbtn.click();
		
		
		//driver.findElement(By.xpath("//input[@id= 'R_txtLogin'] ")).sendKeys("transcend");
		//driver.findElement(By.xpath("//input[@id= 'R_txtPass']")).sendKeys("Tipl@2019");
		//driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
		
		

	}

}
