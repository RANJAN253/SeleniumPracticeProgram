package ScreenShot;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class MultipleScreenshotofPages {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver= new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://www.google.com");
		takesScreenshot(driver,"Google");
		
		driver.get("https://www.selenium.dev");
		takesScreenshot(driver, "Selenium");
		
		driver.get("https://www.github.com");
		takesScreenshot(driver, "github");
		
		driver.quit();
				
	}
	
	public static void takesScreenshot(WebDriver driver, String filename ) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		File trg = new File (System.getProperty("user.dir") + "/Screenshots/" + filename + ".png");
		FileUtils.copyFile(src, trg);
		System.out.println("Screenshot saved: " + trg.getAbsolutePath());
	}

}
