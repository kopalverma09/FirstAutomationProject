
package Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class Dashboard {
	
	WebDriver driver;
	
	public Dashboard(WebDriver driver)
	{
		this.driver = driver;
	}
	
	
	@FindBy(how =How.XPATH, using="//h4[@class='welcomeMessage']") WebElement welcomeMsg;
	@FindBy(how = How.XPATH, using = "//div[@class='course-card row']") List<WebElement> dashboardCourse;
	@FindBy(how = How.CSS, using = "button[class='nav-menu-item']") WebElement signOutBtn;

	 public WebElement welcomeMsg()
	 {
		 
		 welcomeMsg.isDisplayed();
		 return welcomeMsg;
		 
	 }
	 
	 public List<WebElement> dashboardCourse()
	 {
		 
		 return dashboardCourse;
		 
	 }
	 
	public void signOutBtn()
	{
		
		signOutBtn.click();
		
	}
	
	
}
