package Pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
	}

	@FindBy(how = How.XPATH,using ="//input[@name = \"email1\"]") WebElement emailTextBox;
	@FindBy(how = How.XPATH, using = "//input[@name = \"password1\"]") WebElement passwordTextBox;
	@FindBy(how = How.XPATH, using = "//button[text()='Sign in']") WebElement loginBtn;
	@FindBy(how = How.XPATH, using = "//a[text()='New user? Signup']") WebElement singUpLink;
	@FindBy(how = How.XPATH, using = "//div[@class='footer-div']/preceding::div[@class= 'social-btns']/a") List<WebElement> footerLinks;
	@FindBy(how = How.CSS, using= ".header") WebElement signInText;

	public void enterEmail()
	{
		emailTextBox.sendKeys("admin@email.com");
		
	}

	public void enterPassword()
	{
		passwordTextBox.sendKeys("admin@123");
	}
	
	public void clickOnLogin()
	{
		loginBtn.isEnabled();
		
		loginBtn.click();
		
	}
	
	public WebElement signUpLink()
	{
		return singUpLink;
	}
	
	public List<WebElement> footerLinks()
	{
		return footerLinks;
	}
	
	public WebElement signInText()
	{
		
		return signInText;
		
	}
	
}


