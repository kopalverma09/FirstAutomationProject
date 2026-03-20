package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test4 {
	
	@Test
	public void title()
	
	{
		WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
		  String title = driver.getTitle();
		  System.out.println(title);
		 // driver.quit();
	}

}
