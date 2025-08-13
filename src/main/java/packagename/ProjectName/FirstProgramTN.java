package packagename.ProjectName;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class FirstProgramTN 

{
	@Test

	public void testcase1()

	{
	EdgeDriver driver= new EdgeDriver();
	  driver.get("https://www.amazon.in/");
	  driver.manage().window().maximize();
//	 WebElement e1= driver.findElement(By.id("twotabsearchtextbox"));
//	 e1.sendKeys("shoes for man");
//	 WebElement e2 = driver.findElement(By.id("nav-search-submit-button"));
//	 e1.sendKeys("shoes for man"+Keys.ENTER);  
//	 e1.sendKeys(Keys.ENTER);
//	 driver.close();
	 
	}

}
