package Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Modules.BaseClass;

public class ValidLogin extends BaseClass
{
  @Test
  public void validLogin()
  {
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  //login
	  WebElement loginreg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Login or register']")));
	  loginreg.click();
	  System.out.println("Clicked login/register page");
	  System.out.println("-------------------------------");
	  WebElement loginname= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"loginFrm_loginname\"]")));
	  loginname.sendKeys("nayanuu");
	  System.out.println("Entered login name");
	  System.out.println("-------------------------------");
	  WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"loginFrm_password\"]")));
	  pwd.sendKeys("Nayanupatty@1234");
	  System.out.println("Entered password");
	  System.out.println("-------------------------------");
	  WebElement login = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button")));
	  login.click();
	  System.out.println("User Logged In Successfully");
	  System.out.println("-------------------------------");
	  Assert.assertTrue(driver.getCurrentUrl().contains("account/account"),"User login failed with valid credentials");
	  
  }
}
