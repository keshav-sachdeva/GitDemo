package KeshavSachdevaProjects.Frameworks;


import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


/**
 * Hello world!
 */
public class ErrorValidations extends TestComponents {

@Test(dataProvider="getData")
public void test(HashMap<String,String> map) throws IOException
	{
    	
    	landing.login(map.get("email"),map.get("password"));
    	String errr=landing.getErrorMessage();
    	System.out.println("The error message is "+errr);
    	Assert.assertEquals(errr, "Incorrect email or password.");
    	
	}


@DataProvider
public Object[][] getData() throws IOException
{
	List<HashMap<String,String>> data=getJsonToMap(System.getProperty("user.dir")+"\\src\\test\\java\\KeshavSachdevaProjects\\Jsonfile\\data.json");

	return new Object[][] {{data.get(0)},{data.get(1)}};
}
    }



	
