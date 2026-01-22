package KeshavSachdevaProjects.Frameworks;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
/**
 * Hello world!
 */
public class Standalone2 {
    public static void main(String[] args) throws InterruptedException {
    	
    	WebDriver driver=new ChromeDriver();
    	
    	driver.get("https://rahulshettyacademy.com/client");
    	driver.manage().window().maximize();	
    	driver.findElement(By.id("userEmail")).sendKeys("sachdeva.keshav@gmail.com");
    	driver.findElement(By.cssSelector("#userPassword")).sendKeys("Rajma@chawal1");
    	driver.findElement(By.cssSelector("input[type='submit']")).click();
    	
    	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
    	
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".btn.btn-custom")));
    	
    	List<WebElement> products=driver.findElements(By.xpath("//div[@class='card-body']"));
    	String items[]= {"ZARA","ADIDAS"};
    	
    	List<String> itemsNeeded=Arrays.asList(items);
    	
    	for(String text:itemsNeeded)
    	{
    		
    	
    	
    	List<WebElement> price=products.stream().filter(s->s.findElement(By.tagName("b")).getText().contains(text))
    	.collect(Collectors.toList());
    	
    	price.get(0).findElements(By.tagName("button")).get(1).click();
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-container")));
    	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
    	}
    	driver.findElement(By.cssSelector("button[routerlink*='cart']")).click();
    	
    	List<WebElement> cart=driver.findElements(By.cssSelector("div[class='cartSection'] h3"));
    	
    	for(WebElement item:cart)
    		System.out.println(item.getText());
    	Actions a= new Actions(driver);
    	a.moveToElement(driver.findElement(By.xpath("//li[@class='totalRow']/button"))).click().build().perform();
    	driver.findElement(By.cssSelector("input[placeholder='Select Country']")).sendKeys("ind");
    	
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
    	List<WebElement> countries=driver.findElements(By.cssSelector("button .ng-star-inserted"));
    	
    	WebElement country=countries.stream().filter(s->s.getText().equalsIgnoreCase("India")).findFirst().orElse(null);
    	
    	country.click();
    	
    	driver.findElement(By.cssSelector(".btnn")).click();
    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
    	List<WebElement> orderIds=driver.findElements(By.cssSelector("table[align='center'] label[class='ng-star-inserted']"));
    	
    	for(WebElement orderId:orderIds)
    		System.out.println(orderId.getText());
    }}

	
