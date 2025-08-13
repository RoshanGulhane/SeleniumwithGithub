package packagename.ProjectName;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class TestCase1 extends LaunchQuit
{
	@Test
	public void clickgmail()
	{
		WebElement e1=		driver.findElement(By.linkText("Images"));
		e1.click();
	}
	
	
}
