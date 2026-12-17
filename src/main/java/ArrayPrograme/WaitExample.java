package ArrayPrograme;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WaitExample {
	
	
	public static WebDriver driver;

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
    	driver.get("https://example.com");
    	
      // Example 1: Use XPath with contains() to match a dynamic part of the ID
        WebElement dynamicElement = driver.findElement(By.xpath("//*[contains(@id, 'btn_')]"));
        dynamicElement.click();

        // Example 2: Use XPath with starts-with() to match a dynamic part of the ID
        WebElement dynamicElement2 = driver.findElement(By.xpath("//*[starts-with(@id, 'btn_')]"));
        dynamicElement2.click();

        // Close the browser
        driver.quit();
    }


        // Create WebDriverWait instance
       // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for the element to be clickable
       // WebElement dynamicElement = wait.until(
              //  ExpectedConditions.elementToBeClickable(By.id("dynamic_button_id"))
     //   );

        // Click the element when it is clickable
     //   dynamicElement.click();

        // Close the browser
       // driver.quit();
	}

