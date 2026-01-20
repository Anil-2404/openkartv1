package testBase;
import java.time.Duration;
import java.util.Random;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class Baseclass {

	
		// TODO Auto-generated method stub
		

		public WebDriver driver;
		public Logger logger;
		@BeforeClass
		@Parameters({"browser"})

		public void setup(String br)
		{
		logger=LogManager.getLogger(this.getClass());
		
		switch(br.toLowerCase())
		{
			case "chrome":driver=new ChromeDriver();break;
			case "firefox":driver=new FirefoxDriver();break;
			case "edge":driver=new EdgeDriver();break;
			default :System.out.println("invalid browser"); return;
		}
	      
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		
		}
		@AfterClass
		public void teardown()
		{
	    driver.quit();
	     }
		 public static String randomString(int length) {
		        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
		        Random random = new Random();
		        StringBuilder sb = new StringBuilder();

		        for (int i = 0; i < length; i++) 
		        {
		            sb.append(chars.charAt(random.nextInt(chars.length())));
		        }
		        return sb.toString();
		 }
		 public static String randomNumber(int digits) {
			    Random random = new Random();
			    StringBuilder sb = new StringBuilder();

			    for (int i = 0; i < digits; i++) {
			        sb.append(random.nextInt(10)); // 0–9
			    }
			    return sb.toString();
			}
		 
		 public static String randomAlphaNumeric(int length) {
		        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		        Random random = new Random();
		        StringBuilder sb = new StringBuilder();

		        for (int i = 0; i < length; i++) {
		            sb.append(chars.charAt(random.nextInt(chars.length())));
		        }
		        return sb.toString();
		    }
	
		
	}


