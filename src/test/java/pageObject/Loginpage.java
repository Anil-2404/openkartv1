package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Loginpage extends Basepage {
	
	public Loginpage(WebDriver driver)
	{
		super(driver);
	}
	

	@FindBy (xpath="//input[@name='email']")
	WebElement mail;
	
	@FindBy (xpath="//input[@name='password']")
	WebElement pswd;
	
	@FindBy (xpath="//input[@value='Login']")
	WebElement Lgnbtn;
	
	public void setemail(String email)
	{
		mail.sendKeys(email);
	}
	public void setpassword(String password)
	{
		pswd.sendKeys(password);
	}
	
	public void login()
	{
		Lgnbtn.click();
	}
}
