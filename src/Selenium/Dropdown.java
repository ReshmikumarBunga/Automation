package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) {
		 WebDriver driver=new EdgeDriver();
	     driver.get("https://demo.guru99.com/insurance/v1/register.php");
	     driver.manage().window().maximize();
	     Select Title=new Select(driver.findElement(By.id("user_title")));
	     // by using index 
	     Title.selectByIndex(0);
	     // by using value
	     Title.selectByValue("Captain");
	     // by using visible text
	     Title.selectByVisibleText("Master");
	     // by using contains visible text
	     Title.selectByContainsVisibleText("Squadron");
	     // for year
	     Select year=new Select(driver.findElement(By.id("user_dateofbirth_1i")));
	     year.selectByIndex(59);
	     // for month
	     Select month=new Select(driver.findElement(By.id("user_dateofbirth_2i")));
	     month.selectByVisibleText("May");
	     // for date
	     Select date=new Select(driver.findElement(By.id("user_dateofbirth_3i")));
	     date.selectByIndex(28);
	     // for license period
	     Select license_period=new Select(driver.findElement(By.id("user_licenceperiod")));
	     license_period.selectByValue("17");
	     // for occupation
	     Select occupation=new Select(driver.findElement(By.id("user_occupation_id")));
	     occupation.selectByIndex(26);
	     // for First name
	     driver.findElement(By.name("firstname")).sendKeys("Richard");
	     // for surname
	     driver.findElement(By.name("lastname")).sendKeys("Kelvin");
	     // for phone number
	     driver.findElement(By.name("phone")).sendKeys("9988776655");
	     // for address street
	     driver.findElement(By.name("street")).sendKeys("JVLR, Near IIT Bombay");
	     // for city
	     driver.findElement(By.name("city")).sendKeys("Mumbai");
	     // for country
	     driver.findElement(By.name("county")).sendKeys("India");
	     // for post code
	     driver.findElement(By.name("post_code")).sendKeys("400076");
	     // for Email
	     driver.findElement(By.name("email")).sendKeys("richard.kelvin@gmail.com");
	     // for password
	     driver.findElement(By.name("password")).sendKeys("Richard@123");
	     // for conform password
	     driver.findElement(By.name("c_password")).sendKeys("Richard@123");
	     // for create button
	     driver.findElement(By.name("submit")).click();
	     // login email
	     driver.findElement(By.name("email")).sendKeys("richard.kelvin@gmail.com");
	     // for password
	     driver.findElement(By.name("password")).sendKeys("Richard@123");
	     // login button
	     driver.findElement(By.name("submit")).click();
	     
	     
	     
	     
         
	}

}
