package abstractComponents;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;

import projects.pageObjects.Checkout;
import projects.pageObjects.LandingPage;
import projects.pageObjects.Orders;

public class AbstractComponents {
	
	WebDriver driver;
	protected Actions a;

	@FindBy(css="button[routerlink*='cart']")                   	//    	driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();
    WebElement cartClick; 
	
	@FindBy(css="button[routerlink*='orders']")   
	WebElement orders; 
	
	
	public AbstractComponents(WebDriver driver)
	{
		this.driver=driver;
		a=new Actions(driver);
	}

	
	public void waitForElementToAppear(By findBy)
	{
		
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	
    	wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
    	
    }
	
	public void waitForElementToAppear(WebElement findBy)
	{
		
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    	
    	wait.until(ExpectedConditions.visibilityOf(findBy));
    	
	}
	
	public void waitForElementToDisappear(By findBy)
	{
		
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
    	
    	wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
    	
    	
	}
	

public Orders moveToOrders()
{
	orders.click();
	return new Orders(driver);
}

	
	public Checkout moveToCheckout()
	{
		cartClick.click();
		return new Checkout(driver);
	}
}
