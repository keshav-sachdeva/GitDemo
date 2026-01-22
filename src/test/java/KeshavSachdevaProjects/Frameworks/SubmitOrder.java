package KeshavSachdevaProjects.Frameworks;


import java.io.IOException;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import projects.pageObjects.Checkout;
import projects.pageObjects.Confirmation;
import projects.pageObjects.LandingPage;
import projects.pageObjects.Lastpage;
import projects.pageObjects.ProductCatalog;
/**
 * Hello world!
 */
public class SubmitOrder extends TestComponents {

@Test
public void test() throws IOException
	{
    	
    	ProductCatalog catalog=landing.login("sachdeva.keshav@gmail.com","Rajma@chawal1");
    	
    	String items[]= {"ZARA","ADIDAS"};
    	
    	
    	for(String text:items)
    	catalog.addToCart(text);
    	Checkout checkout=catalog.moveToCheckout();
    	
    	
    	checkout.printCartItems();
    	Confirmation confirm=checkout.moveToConfirmationPage();
    	
    	
    	confirm.inputDropdown("ind");
    	confirm.selectCountry("India");
    	Lastpage last=confirm.moveToLastPage();
    	last.printOrderIds();
    	
	}


    }



	
