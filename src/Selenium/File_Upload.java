package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class File_Upload {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement singlefileinput=driver.findElement(By.id("singleFileInput"));
		String filepath="C:\\Users\\Administrator\\Downloads\\Background.png";
		singlefileinput.sendKeys(filepath);
		
		WebElement multiplefileinput=driver.findElement(By.id("multipleFilesInput"));
		String filepath1="C:\\Users\\Administrator\\Downloads\\Background.png";
		String filepath2="C:\\Users\\Administrator\\Downloads\\Black and Orange Modern T shirt Design.png";
		multiplefileinput.sendKeys(filepath1);
	    multiplefileinput.sendKeys(filepath2);
	    
	}

}
