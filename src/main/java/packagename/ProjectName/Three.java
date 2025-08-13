package packagename.ProjectName;

import org.testng.annotations.Test;

public class Three 
{

	@Test(priority=3)          //in case of same priority, it will follows the alphabetical order 
	public void testcase1()
	{
		
	}
	@Test(priority=2)
	public void testcase2()
	{
		
	}
	@Test(priority=1)
	public void testcase3()
	{
		
	}
}
