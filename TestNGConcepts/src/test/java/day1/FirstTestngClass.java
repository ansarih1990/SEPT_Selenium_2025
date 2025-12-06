package day1;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class FirstTestngClass {
	
	
	
  @Test(priority = 1, dependsOnMethods = "c")
  public void a()
  {
	  System.out.println("My testcase 1");
	  Reporter.log("My testcase 1");
  }
  
  
  @Test(priority = 2, enabled = false)
  public void b()
  {
	  System.out.println("My testcase 2");
	  Reporter.log("My testcase 2");
  }
  
  
  @Test(priority = 3, enabled = true)
  public void c()
  {
	  System.out.println("My testcase 3");
	  Reporter.log("My testcase 3");
  }
  
  @Test(invocationCount = 10, threadPoolSize = 10)
  public void d()
  {
	  System.out.println("My testcase 4");
	  Reporter.log("My testcase 4");
  }
  
  
}
