package Login;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import Modules.BaseClass;

public class BlankFields extends BaseClass
{
  @Test
  public void blankFields()
  {
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  //login with invalid password
	  WebElement loginreg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[normalize-space()='Login or register']")));
	  loginreg.click();
	  System.out.println("Clicked login/register page");
	  System.out.println("-------------------------------");
	  WebElement login = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button")));
	  login.click();
	  WebElement warningMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert.alert-error")));
	  String actualMessage = warningMsg.getText().trim();
	  System.out.println("Validation message displayed: " + actualMessage);
	  Assert.assertTrue(actualMessage.length() > 0,"FAIL: Validation message is not displayed to user"); 
  
  }
}
