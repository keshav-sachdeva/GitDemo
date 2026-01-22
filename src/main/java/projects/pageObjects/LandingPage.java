package projects.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {

	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	

	
	@FindBy(id="userEmail")               //driver.findElement(By.id("userEmail")).sendKeys("sachdeva.keshav@gmail.com");
	WebElement userEmail;        
	
	

	@FindBy(css="#userPassword")               
	WebElement passwordEle;                           //driver.findElement(By.cssSelector("#userPassword")).sendKeys("Rajma@chawal1");



	@FindBy(css="input[type='submit']")               
	WebElement submit; 
	


	@FindBy(css=".toast-message")               
	WebElement errorMessage; 
	                                                   //driver.findElement(By.cssSelector("input[type='submit']")).click();

	
	public void launch()
	{
    	driver.get("https://rahulshettyacademy.com/client");

	}
	public ProductCatalog login(String username,String password)
	{
		userEmail.sendKeys(username);
		passwordEle.sendKeys(password);
		submit.click();
		return new ProductCatalog(driver);

	}
	
	public String getErrorMessage()
	{
		waitForElementToAppear(errorMessage);
		return errorMessage.getText();
	}
}
