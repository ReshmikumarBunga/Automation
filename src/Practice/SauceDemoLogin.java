package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class SauceDemoLogin {

	public static void main(String[] args) {
	  WebDriver driver=new EdgeDriver();
	  driver.get("https://www.saucedemo.com/");
	  driver.manage().window().maximize();
	  driver.findElement(By.name("user-name")).sendKeys("standard_user");
	     driver.findElement(By.name("password")).sendKeys("secret_sauce");
	     driver.findElement(By.name("login-button")).click();
	     driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
	     driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
	     driver.findElement(By.id("shopping_cart_container")).click();
	     driver.findElement(By.id("checkout")).click();
	     driver.findElement(By.name("firstName")).sendKeys("David");
	     driver.findElement(By.name("lastName")).sendKeys("Miller");
	     driver.findElement(By.name("postalCode")).sendKeys("500005");
	     driver.findElement(By.name("continue")).click();
	     driver.findElement(By.name("finish")).click();
	     
	     
	     

	}

}
