package CMS.Seleniumframework;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstractcopmonents.Abstracts;

public class ProductCatalog extends Abstracts {
	
	WebDriver driver;
	
	public ProductCatalog(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	// List<WebElement> products=driver.findElements(By.cssSelector(".mb-3"));

	@FindBy(css=".mb-3")
	List<WebElement> products;
	
	
	
	public void loginApplication(String email,String password)
	{
	}
	
	
}
