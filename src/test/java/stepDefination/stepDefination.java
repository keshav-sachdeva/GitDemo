package stepDefination;

import java.io.IOException;

import org.testng.Assert;

import KeshavSachdevaProjects.Frameworks.TestComponents;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import projects.pageObjects.LandingPage;
import projects.pageObjects.ProductCatalog;

public class stepDefination extends TestComponents {
	
	LandingPage landing;
	ProductCatalog catalog;
	
	@Given("The application login page is open")
	public void application_starting_page() throws IOException
	{
		landing=landingPage();
	}
	
	@When("^the username (.+) and  wrong password (.+) is entered and login button is clicked$")
	public void application_login_page(String username, String password)
	{
    	 catalog=landing.login(username,password);

	}
	
	@Then("I should get error message {string}")
	public void error_message(String string)
	{
		Assert.assertEquals(landing.getErrorMessage(), string);
	}
	
	

}
