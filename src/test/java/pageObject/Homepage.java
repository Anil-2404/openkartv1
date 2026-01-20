package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Homepage extends Basepage {
	
	
	public Homepage(WebDriver driver)
	{
		super(driver);
		
	}

	@FindBy(xpath="//span[@class='caret']")
			WebElement lnkAccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkRegister;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement Login;
	
	public void clickmyAccount()
	{
		lnkAccount.click();
		
	}
	public void clickmyRegister()
	{
		lnkRegister.click();
		
	}
	public void clickLogin()
	{
		Login.click();
	}	
}
