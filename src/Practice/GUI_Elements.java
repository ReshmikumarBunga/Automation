package Practice;

import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class GUI_Elements {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("name")).sendKeys("Will Smith");
		driver.findElement(By.id("email")).sendKeys("WillSmith@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9988776655");
		driver.findElement(By.id("textarea")).sendKeys("Plot no-234, sector-53, Ashok Naga, Bangalore, Karnataka, 554431.");
		driver.findElement(By.id("male")).click();
		List<WebElement> CHK=driver.findElements(By.xpath("// input[@type='checkbox' and @class='form-check-input']"));
		System.out.println(CHK.size());
		for(int i=0;i<CHK.size();i++)
		{
			CHK.get(i).click();
		}
		// for country
		    Select country=new Select(driver.findElement(By.id("country")));
			country.selectByValue("india");
			// for colors
			Select color=new Select(driver.findElement(By.id("colors")));
			color.selectByValue("blue");
			// for animal
			Select animal=new Select(driver.findElement(By.id("animals")));
			animal.selectByValue("cheetah");
			driver.findElement(By.id("alertBtn")).click();
			driver.switchTo().alert().accept();
			driver.findElement(By.id("confirmBtn")).click();
			driver.switchTo().alert().dismiss();
			driver.findElement(By.id("promptBtn")).click();
			Alert AltWin =driver.switchTo().alert();
			AltWin.sendKeys("Reshmi");
			AltWin.accept();
			driver.findElement(By.className("//*[@id=\"HTML3\"]/div[1]/div/button"));
			
			
			
	
		     
		
		

	}

}
