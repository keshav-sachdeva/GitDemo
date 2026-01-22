package projects.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import abstractComponents.AbstractComponents;

public class Orders extends AbstractComponents {
	
	WebDriver driver;
	public Orders(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement> cart=driver.findElements(By.cssSelector("div[class='cartSection'] h3"));


	@FindBy(css="tbody .ng-star-inserted:first-of-type")   
	WebElement order; 
	
	
	public boolean verifyProduct(String expected)
	{
		waitForElementToAppear(order);
		System.out.println(order.findElements(By.tagName("td")).get(1).getText());
	    boolean match= order.findElements(By.tagName("td")).get(1).getText().equals(expected);
	    Assert.assertTrue(match);
		return match;
	}


}
