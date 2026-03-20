package test;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.Dashboard;
import Pages.HomePage;
import Pages.LoginPage;

public class LoginValidation {

	@Test
	public void loginPageValidation()
	{
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://freelance-learn-automation.vercel.app/");
		
		HomePage homePage = PageFactory.initElements(driver, HomePage.class);
		
		homePage.menu();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		
	    homePage.loginbutton();
		
	    LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
	    
	    loginPage.signUpLink().isDisplayed();
	    
	    List<WebElement> count = loginPage.footerLinks();
	    
	    System.out.println(count.size());
	    
	    Assert.assertTrue(count.size()>0);
	    
		/*
		 * Iterator it = count.iterator();
		 * 
		 * int footercount = 0;
		 * 
		 * while(it.hasNext()) { it.next(); footercount++; }
		 * 
		 * Assert.assertTrue(footercount>0, "Footer has social media links");
		 */
	    
	    loginPage.enterEmail();
	    
	    loginPage.enterPassword();
	    
	    loginPage.clickOnLogin();	
	    
	    Dashboard dashboard =PageFactory.initElements(driver, Dashboard.class);
	    
	    System.out.println(dashboard.welcomeMsg().getText());
	    
	    Assert.assertTrue(dashboard.welcomeMsg().getText().contains("Welcome"));
	    
	    Assert.assertTrue(dashboard.dashboardCourse().size()>0);
	    
	    homePage.menu();
	    
	    dashboard.signOutBtn();
	    
	    Assert.assertTrue(loginPage.signInText().getText().contains("Sign In"));
	    
	    
	    
		
	}
}
