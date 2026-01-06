package Modules;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Cart extends BaseClass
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
  
  @Test(priority=1 )
  public void cartpageLoad()
  {
	  addProductToCart();
	  openCartPage();
	  
	     
  }
  
  @Test(priority=2, dependsOnMethods = "cartpageLoad" )
  public void updateProductQuantity() 
  { 
	
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  WebElement cart =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"cart\"]/div/div[1]")));
	  cart.click();
	  WebElement qty =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@id='cart_quantity12180e3a92dbdbee7dcadd3b4b20cf25899']")));
      qty.clear();
      System.out.println("Removed quantity");
	  System.out.println("-------------------------------");    
      qty.sendKeys("2");
      WebElement update  =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"cart_update\"]")));
      update.click();
      System.out.println("Updated Quantity");
	  System.out.println("-------------------------------");    
  }
  @Test(priority=3, dependsOnMethods = "updateProductQuantity")
  public void cartTotalCalculation() 
  {
      
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
      System.out.println("Total price of products display");
	  System.out.println("-------------------------------");  
      WebElement total =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"totals_table\"]/tbody/tr[1]/td[2]/span")));
      String totalAmount = total.getText();
      System.out.println("Cart Total Price: " + totalAmount);
      Assert.assertFalse(totalAmount.isEmpty(), "Total price is not displayed");
      System.out.println("-------------------------------");  
  }
  
  @Test(priority=4, dependsOnMethods = "cartTotalCalculation")
  public void removeProductFromCart() 
  {
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  System.out.println("Removing product from cart");
	  System.out.println("-------------------------------");    
	  WebElement cart =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"cart\"]/div/div[1]")));
	  cart.click();
      WebElement removeBtn =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//i[@class='fa fa-trash-o fa-fw']")));
      removeBtn.click();
      WebElement emptyMsg =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div")));
      Assert.assertTrue(emptyMsg.getText().contains("Your shopping cart is empty!"));  
  }
  
  
  
  @Test(priority=5)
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
}

