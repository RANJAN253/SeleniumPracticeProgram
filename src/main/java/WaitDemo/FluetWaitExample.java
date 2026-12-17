package WaitDemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FluetWaitExample {
	public static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		
		//Fluent Wait Declaration
		Wait<WebDriver> mywait = new FluentWait<WebDriver>(driver);
		
    	driver.get("http://dev.upfcerp.com/Loginpage.aspx");
		driver.manage().window().maximize();
		
		WebElement txtusername = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id= 'R_txtLogin']")));
		txtusername.sendKeys("transcend");
		
		WebElement txtpassword = mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id= 'R_txtPass']")));
		txtpassword.sendKeys("Tipl@2019");
		
		WebElement loginbtn = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='btnLogin']")));
		loginbtn.click();
		
		
		//driver.findElement(By.xpath("//input[@id= 'R_txtLogin'] ")).sendKeys("transcend");
		//driver.findElement(By.xpath("//input[@id= 'R_txtPass']")).sendKeys("Tipl@2019");
		//driver.findElement(By.xpath("//input[@id='btnLogin']")).click();
		
		

	}

}