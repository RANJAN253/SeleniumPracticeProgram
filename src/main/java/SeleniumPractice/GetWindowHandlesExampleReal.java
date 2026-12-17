package SeleniumPractice;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
public class GetWindowHandlesExampleReal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();

		try {

			driver.get("https://the-internet.herokuapp.com/windows");

			driver.manage().window().maximize();

			// Step 1: Store parent window ID
			String parentWindow = driver.getWindowHandle();
			System.out.println("Parent ID : " + parentWindow);

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			// Step 2: Open child window
			wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Click Here"))).click();

			// Step 3: Wait for child window
			wait.until(ExpectedConditions.numberOfWindowsToBe(2));

			// Step 4: Get all window IDs
			Set<String> windows = driver.getWindowHandles();

			// Step 5: Identify child window
			for (String window : windows) {

				if (!window.equals(parentWindow)) {

					// Step 6: Switch to child
					driver.switchTo().window(window);

					System.out.println("Child Title : " + driver.getTitle());

					// Step 7: Close child
					driver.close();
				}
			}

			// Step 8: Switch back to parent
			driver.switchTo().window(parentWindow);
			System.out.println("Parent Title : " + driver.getTitle());

		} finally {

			// Step 9: Terminate browser session
			driver.quit();
		}
	}
}
