package Modules;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class BaseClass 
{
	 public static WebDriver driver;
 @BeforeSuite
	  public void setUp() 
	  {
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.get("https://automationteststore.com/");
	  System.out.println("Webpage launched successfully "); 
	  }
	 
@AfterSuite
 	public void exit()
 	{
	 driver.quit();
	 System.out.println("webpage closed successfully ");
 	}
  
}
