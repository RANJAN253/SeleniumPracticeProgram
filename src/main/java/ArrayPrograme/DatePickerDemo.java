package ArrayPrograme;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePickerDemo {
	public static WebDriver driver;
	public static void main(String[] args)
	{
		// 02-May-2025
		String expectedDay = "20";
		String expectedMonth= "January";
		String expectedYear = "2027";
		
		// Lauch Browser
	    WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://jqueryui.com/datepicker/");

		driver.switchTo().frame(0);

		
		// find date picker WebElement to perform click action
		WebElement datepicker = driver.findElement(By.id("datepicker"));
		datepicker.click();

		while(true)
		{
			String calmonth = driver.findElement(By.xpath("//span[@class='ui-datapicker-month']")).getText();
			System.out.println(calmonth);

			String calyear = driver.findElement(By.xpath("//span[@class='ui-datapicker-year']")).getText();
			System.out.println(calyear);

			//span[@class='ui-datepicker-month']
			if(calmonth.equals(expectedMonth) && calyear.equals(expectedYear))
			{
				List<WebElement> dayList= driver.findElements(By.xpath("//table/tbody/tr/td"));
				
				for(WebElement e:dayList)
				{
					String calenderDay = e.getText();
					if(calenderDay.equals(expectedDay))
					{
						e.click();
						break;
					}
				}
				break;
			}
			else
			{
				driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
			}
		}
	}
}

			
		
				

