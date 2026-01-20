package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Registrationpage extends Basepage{

	public Registrationpage(WebDriver driver) 
	{
		super(driver);
		
	}

	@FindBy(xpath="//input[@id='input-firstname']")  WebElement txt_firstName;
	@FindBy(xpath="//input[@id='input-lastname']")  WebElement txt_lastName;
	@FindBy(xpath="//input[@id='input-email']")  WebElement txt_eMail;
	@FindBy(xpath="//input[@id='input-telephone']")  WebElement txt_telephone;
	@FindBy(xpath="//input[@id='input-password']")  WebElement txt_password;
	@FindBy(xpath="//input[@id='input-confirm']")  WebElement txt_passwordConfirm;
	@FindBy(xpath="//input[@name='agree']")  WebElement txt_agree;
	@FindBy(xpath="//input[@value='Continue']") WebElement txt_contnue;
	//input[@id='input-firstname']
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement confmsg;
	
	public void setfirstname(String fname)
	{
		txt_firstName.sendKeys(fname);
		
	}
	
	public void setlasttname(String lname)
	{
		txt_lastName.sendKeys(lname);
		
	}
	
	public void setmail(String mail)
	{
		txt_eMail.sendKeys(mail);
		
	}
	
	public void settelephone(String tel)
	{
		txt_telephone.sendKeys(tel);
		
	}
	
	public void setpassword(String pwd)
	{
		txt_password.sendKeys(pwd);
		
	}
	
	public void setconfirmpassword(String pwd)
	{
		txt_passwordConfirm.sendKeys(pwd);
		
	}
	public void setPrivacypolicy()
	{
		txt_agree.click();
		
	}
	public void setclickcontinue()
	{
		txt_contnue.click();
		
	}
	
	
public String getConfirmationmsg()
{
try

{
	return (confmsg.getText());
	
}
	catch(Exception e)
	{

return (e.getMessage());



	}



}


}