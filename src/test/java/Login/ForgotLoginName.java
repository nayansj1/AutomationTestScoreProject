package Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Modules.BaseClass;

public class ForgotLoginName extends BaseClass
{
  @Test
  public void forgotLoginName() 
  {
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 
	  WebElement loginreg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Login or register']")));
	  loginreg.click();
	  System.out.println("Clicked login/register page");
	  System.out.println("-------------------------------");
	  WebElement forgot = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Forgot your login?']")));
	  forgot.click();
	  System.out.println("Clicked forgot password? link, and navigated to reset password");
	  System.out.println("-------------------------------");
	  WebElement lastname = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='forgottenFrm_lastname']")));
	  lastname.sendKeys("P P");
	  System.out.println("Entered last name");
	  System.out.println("-------------------------------");
	  WebElement email = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='forgottenFrm_email']")));
	  email.sendKeys("Frankensteinj06@gmail.com");
	  System.out.println("Entered email id");
	  System.out.println("-------------------------------");
	  WebElement submit = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@title='Continue']")));
	  submit.click();
	  By successMsg = By.cssSelector(".alert.alert-success");
	  WebElement success = new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfElementLocated(successMsg));
      Assert.assertTrue(success.getText().contains("Success: Your login name reminder has been sent to your e-mail address.")); 
      System.out.println("Success: Your login name reminder has been sent to your e-mail address.");
	  System.out.println("-------------------------------");
  }
}
