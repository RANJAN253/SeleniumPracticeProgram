package ArrayPrograme;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DownloadContent {
	
	public static WebDriver driver;
	public static void main(String[] args) throws InterruptedException
	{
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
    	driver.get("http://dev.upfcerp.com/Loginpage.aspx");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id= 'R_txtLogin'] ")).sendKeys("transcend");
		driver.findElement(By.xpath("//input[@id= 'R_txtPass']")).sendKeys("Tipl@2019");
		driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
		Thread.sleep(3000);
		
		WebElement content1 = driver.findElement(By.tagName("tbody"));
		
		System.out.print("Page content is : "+content1.getText());
		
		WebElement content = driver.findElement(By.tagName("tr"));
		
		System.out.print("Page content is : "+content.getText());
		
		driver.close();
	}

}
