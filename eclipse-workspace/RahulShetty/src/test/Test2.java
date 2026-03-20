package test;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Test2 {
	
	
	@Test
	public void abc() throws IOException, InterruptedException
	{
		 {
				// TODO Auto-generated method stub
				 WebDriver driver = new ChromeDriver();
				  driver.manage().window().maximize();
				  driver.get("https://rahulshettyacademy.com/locatorspractice/");
				  driver.findElement(By.id("inputUsername")).sendKeys("contacts@rahulshettyacademy.com");
				  driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");
				  driver.findElement(By.xpath("//button[@type='submit']")).click();
				  Thread.sleep(5000);
				  //System.out.println("Screenshot taken");
				  String title = driver.getTitle();
				  System.out.println(title);
				//  File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				//  FileUtils.copyFile(src, new File("C:\\Users\\kopal\\Screenshots\\screenshots.png"));
				  
				 
				  
				 // driver.quit();
				  

			}
	}

}
