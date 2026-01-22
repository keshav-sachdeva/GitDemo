package projects.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractComponents;

public class Checkout extends AbstractComponents {
	
	WebDriver driver;
	public Checkout(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement> cart=driver.findElements(By.cssSelector("div[class='cartSection'] h3"));


	@FindBy(css="div[class='cartSection'] h3")
	List<WebElement> cart;
	
	@FindBy(xpath="//li[@class='totalRow']/button")
	WebElement checkout;
	
	public void printCartItems()
	{
		for(WebElement item:cart)
		System.out.println(item.getText());
	}

	
	public Confirmation moveToConfirmationPage()
	{
		a.moveToElement(checkout).click().build().perform();
		return new Confirmation(driver);

	}
}
