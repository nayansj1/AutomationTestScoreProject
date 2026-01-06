package Modules;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Checkout extends BaseClass
{
	public void validLogin()
	  {
		  
		 
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		  System.out.println("Clicked login");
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
		  
		  
	  }
	public void addProductToCart() 
	  {
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		  System.out.println("Adding product to the cart");
		  System.out.println("-------------------------------");
	      wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	      WebElement apparel  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[2]/a")));
	      apparel.click();
	      System.out.println("Clicked apparel");
		  System.out.println("-------------------------------");
	      WebElement firstproduct  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[2]/div[2]/div[3]/a/i")));
	      firstproduct.click();
	      System.out.println("Clicked on product");
		  System.out.println("-------------------------------");
	      WebElement addtocart  =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='cart']")));
	      addtocart.click();
	      System.out.println("Added product to the cart");
		  System.out.println("-------------------------------");    
	  }
	public void openCartPage() 
	  {
		    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		    WebElement cartMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"main_menu_top\"]/li[3]")));
		    cartMenu.click();
		    System.out.println("Opened cart page");
		    System.out.println("-------------------------------");    
		}
	@Test(priority = 1)
	public void checkoutWithoutLogin()
	{

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	    addProductToCart();
	    openCartPage();
	    System.out.println("Attempting checkout without login");
	    System.out.println("-------------------------------");
	    WebElement checkoutBtn =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"cart_checkout1\"]")));
	    checkoutBtn.click();
	    // Verify redirected to login/register page
	    WebElement loginHeader =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/h1/span[1]")));
	    Assert.assertTrue(loginHeader.isDisplayed(),"User is not redirected to login/register page");
	    System.out.println("Redirected to Login/Register page successfully");
	}
	  
	@Test(priority = 2)
	 public void proceedToCheckout() 
	  {
		  addProductToCart();
		  openCartPage();
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		  System.out.println("Checkout");
		  System.out.println("-------------------------------");  
	      WebElement checkout =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"cart_checkout1\"]")));
	      checkout.click();
	      System.out.println("Clicked on checkout");
		  System.out.println("-------------------------------"); 
		  validLogin();
		  System.out.println("Checkout page is opened");
		  System.out.println("-------------------------------"); 
	 }
	
	@Test(priority=3, dependsOnMethods = "proceedToCheckout" )
	public void editShipping()
	{
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		 WebElement edit =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div[1]/div/div[2]/table[1]/tbody/tr/td[4]/a")));
		 edit.click();
		 System.out.println("Edit shipping is opened to edit the address");
		 System.out.println("-------------------------------");
		 WebElement save =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"shipping\"]/div[3]/div[2]/div/button/i")));
		 save.click();
		 System.out.println("Saved and proceeded to next");
		 System.out.println("-------------------------------");
	}
	
	@Test(priority=4, dependsOnMethods = "editShipping" )
	public void palceOrder()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		WebElement place =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"checkout_btn\"]")));
		place.click();
		System.out.println("Order is placed");
		System.out.println("-------------------------------");
		WebElement msg =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/h1")));
		Assert.assertTrue(msg.isDisplayed(),"Order success message not displayed");
	}
	
	
}
