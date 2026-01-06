package Modules;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Home extends BaseClass
{
  @Test
  public void homepage() 
  {
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  //JavascriptExecutor js = (JavascriptExecutor)driver;
	  WebElement home = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='active menu_home']")));
	  home.click();
	  System.out.println("Home page loaded successfully");
	  System.out.println("----------------------------------------------");
	  String expected = "A place to practice your automation skills!";
      Assert.assertTrue(driver.getTitle().contains(expected),"Home page title mismatch");
      System.out.println("Home Page Title is Same as Expected, " + driver.getTitle());
	  System.out.println("----------------------------------------------");
	  //Subcategory
	  Actions ac = new Actions(driver);
	  WebElement specials = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='active menu_home']")));
	  ac.moveToElement(specials).perform();
	  System.out.println("Mouse hovered on the specials option");
	  //clicking first option
	  WebElement special = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("menu_text")));
	  special.click();
	  System.out.println("Clicked on specials option");
	  System.out.println("----------------------------------------");
	  WebElement account = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='active menu_home']")));
	  ac.moveToElement(account).perform();
	  System.out.println("Mouse hovered on the Account option");
	  //clicking second option
	  WebElement accnt = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"main_menu\"]/li[2]/a/span")));
	  accnt.click();
	  System.out.println("Clicked on Account option");
	  System.out.println("----------------------------------------");
	  //searching functionality
	  WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='filter_keyword']")));
	  search.sendKeys("Shampoo");
	  WebElement srchbtn= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='fa fa-search']")));
	  srchbtn.click();
	  System.out.println("Searched a product called shampoo");
	  System.out.println("----------------------------------------");
	  //searching blank input
	  WebElement srchblnk =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='filter_keyword']"))); 
	  srchblnk.sendKeys(" ");
	  WebElement srchbtn2= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='fa fa-search']")));
	  srchbtn2.click();
	  WebElement message = driver.findElement(By.xpath("//*[contains(text(),'There is no product that matches the search criteria')]"));
	  String actualMessage = message.getText();
	  String expectedMessage = "There is no product that matches the search criteria.";
	  Assert.assertEquals(actualMessage, expectedMessage,"Validation message mismatch for blank search");
	  System.out.println("Searching blank input");
	  System.out.println("----------------------------------------");
  }
}

		