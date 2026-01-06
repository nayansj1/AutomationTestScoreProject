package Modules;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductCategories extends BaseClass
{
	public void validLogin()
	{
		  
		 
		  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		  WebElement login=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"customer_menu_top\"]/li/a")));
		  login.click();
		  System.out.println("Clicked login/register");
		  System.out.println("-------------------------------");
		  WebElement loginname= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"loginFrm_loginname\"]")));
		  loginname.sendKeys("nayanuu");
		  System.out.println("Entered login name");
		  System.out.println("-------------------------------");
		  WebElement pwd = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"loginFrm_password\"]")));
		  pwd.sendKeys("Nayanupatty@1234");
		  System.out.println("Entered password");
		  System.out.println("-------------------------------");
		  WebElement login2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"loginFrm\"]/fieldset/button")));
		  login2.click();
		  System.out.println("User Logged In Successfully");
		  System.out.println("-------------------------------");
		  
		  
	}
  @Test(priority =1)
  public void categorypageLoad() 
  {
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  WebElement makeupcate= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[3]/a")));
	  makeupcate.click();
	  System.out.println("Opened Makeup category");
	  System.out.println("-------------------------------");
  }
  
  @Test(priority = 2)
  public void productListing() 
  {
	  System.out.println("Product Listing");
	  System.out.println("-------------------------------");
      List<WebElement> products = driver.findElements(By.tagName("li"));
      System.out.println("Products displayed: " + products.size());
      for(WebElement product:products)
      {
    	  System.out.println("Products  " + product.getText());
      }
  }
  
  @Test(priority = 3)
  public void openProductDetails() 
  {
	  System.out.println("Product details");
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  WebElement product =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[1]/div[2]/a/img")));
      product.click();
      System.out.println("Product clicked and product details page is opened");
      System.out.println("-------------------------------");
  }
  
  @Test(priority=4)
  public void addProductsToCart() 
  {
	  JavascriptExecutor js = (JavascriptExecutor)driver;
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  System.out.println("Adding multiple products to the cart");
	  System.out.println("-------------------------------");
      wait = new WebDriverWait(driver, Duration.ofSeconds(20));
      WebElement apparel  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[2]/a")));
      apparel.click();
      System.out.println("Clicked apparel category");
      WebElement firstproduct  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[2]/div[2]/div[3]/a/i")));
      firstproduct.click();
      System.out.println("Clicked on product");
      WebElement addtocart  =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@class='cart']")));
      addtocart.click();
      System.out.println("Added apparel category product to the cart");
      WebElement skincare  =  wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[4]/a")));
      skincare.click();
      System.out.println("Clicked on Skincare category");
      js.executeScript("window.scrollBy(0, 300)");
      WebElement secondproduct =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[2]/div[2]/a/img")));
      secondproduct.click();
      System.out.println("Clicked on product");
      WebElement addtocart2 =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"product\"]/fieldset/div[4]/ul/li/a")));
      addtocart2.click();
      System.out.println("Added skincare category product to the cart");
      System.out.println("-------------------------------");
  }
  
  @Test(priority=5)
  public void outofStockProduct() 
  {
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  System.out.println("Out of stock product");
	  System.out.println("-------------------------------");
	  WebElement apparel  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[2]/a")));
      apparel.click();
      System.out.println("Clicked apparel category");
      WebElement product  =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[2]/a/img")));
      product.click();
      System.out.println("Clicked on apparel category out of stock product");
      WebElement disabledButtons =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"product\"]/fieldset/div[5]/ul/li/span")));
      String buttonText = disabledButtons.getText();
      Assert.assertTrue(buttonText.contains("Out of Stock"),"Out-of-stock restriction not applied");
      System.out.println("Out-of-stock product cannot be added to cart");
      System.out.println("-------------------------------");
  }
  
  @Test(priority = 6)
  public void addToWishlist()
  {
	  validLogin();
	  System.out.println("Adding product to wishlist");
	  System.out.println("-------------------------------");
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  WebElement men =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[6]/a")));
	  men.click();
	  System.out.println("Clicked on Men category");
	  WebElement product =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[2]/div[1]/div[2]/a/img")));
	  product.click();
	  System.out.println("Clicked on Men category product");
      WebElement wishlist =wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"product\"]/fieldset/div[6]/a[2]")));
      wishlist.click();
      System.out.println("Product added to wishlist");
      System.out.println("-------------------------------");
  }
  
  @Test(priority = 7)
  public void calltoOrder()
  {
	  System.out.println("Call to order");
	  System.out.println("-------------------------------");
	  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	  WebElement makeupcate= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"categorymenu\"]/nav/ul/li[3]/a")));
	  makeupcate.click();
	  System.out.println("Opened Makeup category");
	  WebElement product=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"maincontainer\"]/div/div/div/div/div[3]/div[1]/div[2]/a/img")));
	  product.click();
	  System.out.println("Clicked on product which has call to order option");
	  WebElement call=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"product\"]/fieldset/div[3]/ul/li/a")));
	  call.click();
	  System.out.println("Clicked on call to oder button, new page opened");
	  WebElement firstname=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("first_name")));
	  firstname.sendKeys("Nayanthara");
	  System.out.println("Entered First Name");
	  WebElement email=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("email")));
	  email.sendKeys("nayantharakg@gmail.com");
	  System.out.println("Entered email address");
	  WebElement enquiry=wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("enquiry")));
	  enquiry.sendKeys("Order pls");
	  System.out.println("Typed Enquiry");
	  WebElement submit=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"ContactUsFrm\"]/div[2]/div[2]/button")));
	  submit.click();
	  System.out.println("Submitted");
	  System.out.println("Your enquiry has been successfully sent to the store owner!");
	  System.out.println("----------------------------------------------------------------");
  }
  
}

