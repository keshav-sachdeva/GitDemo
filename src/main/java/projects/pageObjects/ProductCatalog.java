package projects.pageObjects;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import abstractComponents.AbstractComponents;

public class ProductCatalog extends AbstractComponents {

	WebDriver driver;
	
	public ProductCatalog(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	

	@FindBy(css="div[class='card-body']")                   	//List<WebElement> products=driver.findElements(By.xpath("//div[@class='card-body']"));
    List<WebElement> products;     
	

	@FindBy(css="button[routerlink*='cart']")                   	//    	driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();
    WebElement cartClick;  
	

	
	By productsBy=By.cssSelector("div[class='card-body']");
	By toast=By.cssSelector(".toast-container");
	By spinner=By.cssSelector(".ng-animating");

	

	public List<WebElement> getProducts()
	{
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public void addToCart(String item)
	{

    	List<WebElement> price=getProducts().stream().filter(s->s.findElement(By.tagName("b")).getText().contains(item))
    	.collect(Collectors.toList());
    	
    	price.get(0).findElements(By.tagName("button")).get(1).click();
    	
    	waitForElementToAppear(toast);
    	waitForElementToDisappear(spinner);
	}
	
	
	
	
}
