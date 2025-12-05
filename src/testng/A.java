package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Selday1.I;

public class A implements I {
       
	@Test
	void open_browser() throws InterruptedException
	{
	WebDriver driver = new ChromeDriver();
	driver.get(baseurl);
	driver.manage().window().maximize();
	Thread.sleep(3000);
	
	}
}
