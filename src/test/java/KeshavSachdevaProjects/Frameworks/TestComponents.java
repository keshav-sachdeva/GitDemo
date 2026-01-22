package KeshavSachdevaProjects.Frameworks;
import org.apache.commons.io.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import projects.pageObjects.LandingPage;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
public class TestComponents {
	
	WebDriver driver;
	LandingPage landing;

	public WebDriver invokeBrowser() throws IOException
	{
		/*Properties prop=new Properties();
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"//src//main//java//projects//resources//GlobalProperties.properties");
		prop.load(fis);
		String browser=prop.getProperty("browser");*/
		
		//String browserName=System.getProperty("browser");
		//if(browserName.contains("chrome")) {
			ChromeOptions options=new ChromeOptions();

			/*if(browserName.contains("headless")) {
				options.addArguments("headless");
			}*/
		
			driver=new ChromeDriver(options); 
			//driver.manage().window().setSize(new Dimension(1440,900));
		
		
 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		return driver;
	}
	
	public LandingPage landingPage() throws IOException {
		
		driver=invokeBrowser();
		LandingPage landing=new LandingPage(driver);
    	landing.launch();
    	return landing;
	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException
	{
		landing=landingPage();
		return landing;

	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown()
	{
		driver.quit();
	}

	
	public List<HashMap<String, String>> getJsonToMap(String path) throws IOException
	{
		String jsonContent=FileUtils.readFileToString(new File(path),
				StandardCharsets.UTF_8);                                //jSON to String         
		
		ObjectMapper mapper=new ObjectMapper();                          //String to hashmap
		
		List<HashMap<String,String>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String,String>>>(){});
		
		return data;
	}
}
