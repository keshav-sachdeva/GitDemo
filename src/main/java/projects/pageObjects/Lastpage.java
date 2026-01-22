package projects.pageObjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractComponents.AbstractComponents;

public class Lastpage extends AbstractComponents {
	
	WebDriver driver;
	public Lastpage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement> cart=driver.findElements(By.cssSelector("div[class='cartSection'] h3"));


	@FindBy(css="table[align='center'] label[class='ng-star-inserted']")
	List<WebElement> orderIds;
	
	



	public void printOrderIds() {
		for(WebElement orderId:orderIds)
			System.out.println(orderId.getText());		
	}

	
	
}
