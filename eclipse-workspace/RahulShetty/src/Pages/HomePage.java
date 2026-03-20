package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class HomePage {
	
	WebDriver driver;

	
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
	}
	
	@FindBy(how=How.XPATH, using="//img[@alt = 'menu']") WebElement menu;
	@FindBy(how = How.XPATH, using = "//button[text()='Log in']") WebElement loginbutton;
	
	public void menu()
	{
		menu.click();
	}
	
	public void loginbutton()
	{
		
		loginbutton.click();
		
	}

}
