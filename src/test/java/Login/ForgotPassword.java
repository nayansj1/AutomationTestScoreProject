package Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Modules.BaseClass;

public class ForgotPassword extends BaseClass
{
  @Test
  public void forgotpassword()
  {
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	 
	  WebElement loginreg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Login or register']")));
	  loginreg.click();
	  System.out.println("Clicked login/register page");
	  System.out.println("-------------------------------");
	  WebElement forgot = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Forgot your password?']")));
	  forgot.click();
	  System.out.println("Clicked forgot password? link, and navigated to reset password");
	  System.out.println("-------------------------------");
	  WebElement loginname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='forgottenFrm_loginname']")));
	  loginname.sendKeys("nayanuu");
	  System.out.println("Entered login name");
	  System.out.println("-------------------------------");
	  WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='forgottenFrm_email']")));
	  email.sendKeys("Frankensteinj06@gmail.com");
	  System.out.println("Entered email id");
	  System.out.println("-------------------------------");
	  WebElement submit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='fa fa-check']")));
	  submit.click();
	  By successMsg = By.cssSelector(".alert.alert-success");
	  WebElement success = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(successMsg));
      Assert.assertTrue(success.getText().contains("Success: Password reset link has been sent to your e-mail address.")); 
      System.out.println("Success: Password reset link has been sent to your e-mail address.");
	  System.out.println("-------------------------------");
      
  }
  }

