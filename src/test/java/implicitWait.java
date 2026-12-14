

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.Test;
import org.testng.annotations.Test;
;

public class implicitWait {
	@Test
	public static void test()
	{
	
		WebDriver drv = new ChromeDriver();
		drv.get("http:\\www.google.com");
		drv.manage().window().maximize();
		//drv.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		drv.findElement(By.name("example"));
		
		
	}

}
