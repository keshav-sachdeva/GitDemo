package projects.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractComponents;

public class Confirmation extends AbstractComponents {

	WebDriver driver;
	
	public Confirmation(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	

	
	@FindBy(css="input[placeholder='Select Country']")               //    	driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("ind");
    WebElement countryDropdown;        
	
	

	@FindBy(css="button .ng-star-inserted")               
	List<WebElement> countries;                           //driver.findElements(By.cssSelector("button .ng-star-inserted"));

	


	@FindBy(css=".btnn")               
	WebElement placeOrder;  

	By dropdown=By.cssSelector(".ta-results");
	
	By toast=By.cssSelector("#toast-container");
	                                                   

	
	public void inputDropdown(String text)
	{
		countryDropdown.sendKeys(text);
		waitForElementToAppear(dropdown);
		
	}
	public void selectCountry(String country)
	{
    	countries.stream().filter(s->s.getText().equalsIgnoreCase(country)).findFirst().orElse(null).click();
    }
	
	public Lastpage moveToLastPage()
	{
		placeOrder.click();
		waitForElementToAppear(toast);
		return new Lastpage(driver);
	}
}
