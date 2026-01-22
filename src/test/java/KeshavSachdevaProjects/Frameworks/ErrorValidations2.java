package KeshavSachdevaProjects.Frameworks;


import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import projects.pageObjects.Checkout;
import projects.pageObjects.Confirmation;
import projects.pageObjects.LandingPage;
import projects.pageObjects.Lastpage;
import projects.pageObjects.Orders;
import projects.pageObjects.ProductCatalog;
/**
 * Hello world!
 */
public class ErrorValidations2 extends TestComponents {

	ProductCatalog catalog;
	Orders order;
@Test
public void addOrders() throws IOException
	{
	catalog=landing.login("sachdeva.keshav@gmail.com","Rajma@chawal1");
	
	String items[]= {"ZARA","ADIDAS"};
	
	
	for(String text:items)
	catalog.addToCart(text);
	}

@Test(dependsOnMethods= {"addOrders"})
public void checkOrder()
{
	catalog=landing.login("sachdeva.keshav@gmail.com","Rajma@chawal1");
	Orders order=catalog.moveToOrders();
	System.out.println(order.verifyProduct("ADIDAS ORIGINAL"));

	
}


    }



	
