package Register;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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
	  System.out.println("Blank Fields Validation");
	  System.out.println("-------------------------------");
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  WebElement newuser1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"customer_menu_top\"]/li/a")));
	  newuser1.click();
	  System.out.println("Clicked login/register page");
	  System.out.println("-------------------------------");
	  WebElement reg  =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@title='Continue']")));
	  reg.click();
	  System.out.println("Navigated to register page");
	  System.out.println("-------------------------------");
	  WebElement privacy = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='AccountFrm_agree']")));
	  privacy.click();
	  WebElement conitnue = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@title='Continue']")));
	  conitnue.click();
	  WebElement warningMsg = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".alert.alert-error")));
	  String actualMessage = warningMsg.getText().trim();
	  System.out.println("Validation message displayed: " + actualMessage);
	  Assert.assertTrue(actualMessage.length() > 0,"FAIL: Validation message is not displayed to user");
	  //By warningMsg = By.cssSelector(".alert.alert-error");
	 // Assert.assertTrue(driver.findElement(warningMsg).isDisplayed());
	  
  }
}
