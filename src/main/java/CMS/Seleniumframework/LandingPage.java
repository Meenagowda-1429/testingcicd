package CMS.Seleniumframework;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstractcopmonents.Abstracts;

public class LandingPage extends Abstracts{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	// WebElement userEmail= driver.findElement(By.id("userEmail"));

	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement submit;
	
	public void loginApplication(String email,String password)
	{
	userEmail.sendKeys(email);
	passwordEle.sendKeys(password);
	submit.click();
	}
	
	
}
