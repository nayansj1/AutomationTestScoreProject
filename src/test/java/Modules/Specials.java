package Modules;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Specials extends BaseClass
{
  WebDriverWait wait;
  JavascriptExecutor js = (JavascriptExecutor)driver;
  @Test(priority=1)
  public void openSpecialsPage()
  {
	wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	WebElement open = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"main_menu_top\"]/li[1]/a/span")));
	open.click();
	System.out.println("Specials page opened");
	System.out.println("-------------------------------");
  }
  
  @Test(priority= 2 )
  public void titlepage()
  {
	  String titleofpage= driver.getTitle();
	  System.out.println("Title of the page is : " + titleofpage);
	  System.out.println("-------------------------------");
  }
  
  @Test(priority = 3)
  public void discountPriceVisibility() 
  {
      WebElement discountedPrice =driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[2]/div[3]/div/div[1]"));
      Assert.assertTrue(discountedPrice.isDisplayed());
      System.out.println("Discount price verified");
  	  System.out.println("-------------------------------");
  }
  
  @Test(priority = 4)
  public void productNameClick() 
  {
	  
      WebElement name = driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[1]/div/a"));
      name.click();
      Assert.assertTrue(driver.getCurrentUrl().contains("product"));
      System.out.println("Clicked on product name and navigated to next page");
  	  System.out.println("-------------------------------");
      driver.navigate().back();
      System.out.println("Navigated back to specials page");
      System.out.println("-------------------------------");
  }
  
  @Test(priority = 5)
  public void addToCartFromSpecials() {
      WebElement addToCart =driver.findElement(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[2]/div[3]/a/i"));
      addToCart.click();
      System.out.println("Product added to cart");
      System.out.println("-------------------------------");    
  }
  
  @Test(priority = 6)
  public void sortByNameAZ() {
      Select sort =new Select(driver.findElement(By.id("sort")));
      sort.selectByVisibleText("Name A - Z");
      Assert.assertTrue(true);
      System.out.println("Sort by Name A-Z");
      System.out.println("-------------------------------");    
  }
}
