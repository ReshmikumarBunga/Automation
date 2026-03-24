package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Dynamic_WebTable {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		// Total Rows (Count rows in tbody)
		List<WebElement> rows=driver.findElements(By.xpath("//*[@id=\"rows\"]/tr"));
		System.out.println("Total rows: " + rows.size());
		
		// Total coloumns (Using header row)
		List<WebElement> coloumns=driver.findElements(By.xpath("//*[@id=\"headers\"]/th"));
		System.out.println("Total coloumns: " + coloumns.size());
		
		// get value of a specific cell
		WebElement cell=driver.findElement(By.xpath("//*[@id=\"rows\"]/tr[3]/td[1]"));
		String Value=cell.getText();
		System.out.println("value in 3rd row and 1st coloumn: " + Value);

	}

}
