package testng;

import org.bouncycastle.crypto.prng.ThreadedSeedGenerator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
 
public class A1 {                                                       //Do not use main mathod in TestNG because Testng notation have to put//
    @Test        
	void Open_Browser() throws InterruptedException
	{ WebDriver driver = new ChromeDriver();
	driver.get("https://www.selenium.dev/selenium/web/web-form.html");
	driver.manage().window().maximize();
	Thread.sleep(3000);
		
	}
}
