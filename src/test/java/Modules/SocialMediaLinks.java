package Modules;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SocialMediaLinks extends BaseClass
{
  @Test
  public void links() 
  {
	  System.out.println("Facebook link open");
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  WebElement facebook =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/header/div[2]/div/div[4]/div/div/a[1]")));
	  facebook.click();
	  System.out.println("Facebook login link is opened");
	  System.out.println("-------------------------------");
	  System.out.println("Twitter link open");
	  WebElement twitter =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/header/div[2]/div/div[4]/div/div/a[2]")));
	  twitter.click();
	  System.out.println("Twitter login link is opened");
	  System.out.println("-------------------------------");
	  System.out.println("LinkedIn link open");
	  WebElement linkedin =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("/html/body/div/header/div[2]/div/div[4]/div/div/a[3]")));
	  linkedin.click();
	  System.out.println("linkedin login link is opened");
	  System.out.println("-------------------------------");
  }
}
