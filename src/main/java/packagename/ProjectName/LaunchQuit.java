package packagename.ProjectName;

import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class LaunchQuit 
{
	EdgeDriver driver;
	@BeforeMethod
	public void launch()
	{
		 driver =new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
	}
	@AfterMethod
	public void quit() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}
	
	
	
}
