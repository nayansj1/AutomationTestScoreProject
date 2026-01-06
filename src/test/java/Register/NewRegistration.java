package Register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Modules.BaseClass;

public class NewRegistration extends BaseClass 
{
	  @Test
	  public void register()
	  {
		  JavascriptExecutor js = (JavascriptExecutor)driver;
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		  //Register a new user
		  WebElement newuser = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"customer_menu_top\"]/li/a")));
		  newuser.click();
		  System.out.println("Clicked login/register page");
		  System.out.println("-------------------------------");
		  WebElement reg  =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@title='Continue']")));
		  reg.click();
		  System.out.println("Navigated to register page");
		  System.out.println("-------------------------------");
		  WebElement frstname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_firstname']")));
		  frstname.sendKeys("Nayany");
		  System.out.println("Entered first name");
		  System.out.println("-------------------------------");
		  WebElement lastname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_lastname']")));
		  lastname.sendKeys("P P");
		  System.out.println("Entered last name");
		  System.out.println("-------------------------------");
		  WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_email']")));
		  email.sendKeys("Frankensteinj06@gmail.com");
		  System.out.println("Entered email");
		  System.out.println("-------------------------------");
		  WebElement address = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_address_1']")));
		  address.sendKeys("Panaparambil");
		  System.out.println("Entered address");
		  System.out.println("-------------------------------");
		  js.executeScript("window.scrollBy(0, 500)");
		  WebElement city = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_city']")));
		  city.sendKeys("Bangalore");
		  System.out.println("Entered street");
		  System.out.println("-------------------------------");
		  WebElement country = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@id='AccountFrm_country_id']")));
		  Select cn = new Select(country);
		  cn.selectByVisibleText("United Kingdom");
		  System.out.println("Selected country");
		  System.out.println("-------------------------------");
		  WebElement state = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("AccountFrm_zone_id")));
		  Select st = new Select(state);

		  System.out.println("Available State options:");
		  for (WebElement option : st.getOptions()) {
		      System.out.println("-> " + option.getText());
		  }
		  
		  //wait.until(driver -> new Select(state).getOptions().size() > 1);
		  st.selectByVisibleText("Bedfordshire");
		  System.out.println("Selected state");
		  System.out.println("-------------------------------");
		  WebElement zip = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_postcode']")));
		  zip.sendKeys("680302");
		  System.out.println("Entered Zip code");
		  System.out.println("-------------------------------");
		  
		  WebElement loginname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_loginname']")));
		  loginname.sendKeys("nayanuu");
		  System.out.println("Entered password");
		  System.out.println("-------------------------------");
		  WebElement pass = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_password']")));
		  pass.sendKeys("Nayanupatty@1234");
		  js.executeScript("window.scrollBy(0, 500)");
		  WebElement pass2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_confirm']")));
		  pass2.sendKeys("Nayanupatty@1234");
		  System.out.println("Entered password again");
		  System.out.println("-------------------------------");
		  WebElement subscribe = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_newsletter0']")));
		  subscribe.click();
		  System.out.println("Selected Subscription");
		  System.out.println("-------------------------------");
		  WebElement privacy = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_agree']")));
		  privacy.click();
		  WebElement conitnue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@title='Continue']")));
		  conitnue.click();
		  System.out.println("Registration completed");
		  System.out.println("-------------------------------");
		  WebElement nav = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@title='Continue']")));
		  nav.click();
		  System.out.println("Navigated to my account page");
		  System.out.println("-------------------------------");  
	  }
}
