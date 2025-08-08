package SessionTwo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class annotations {
	@Test(priority=3)
	public void tc1() {
		System.out.println("Test Case 1");
	}
	@Test(priority=2)
	public void tc2() {
		System.out.println("Test Case 2");
	}
	@Test
	public void tc3() {
		System.out.println("Test Case 3");
	}
	@Test(priority=1)
	public void tc4() {
		System.out.println("Test Case 4");
	}
	
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Before Method");
	}
	@AfterMethod
	public void AfterMethod() {
		System.out.println("After Method");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("Before Test");
	}
	@AfterTest
	public void AfterTest() {
		System.out.println("After Test");
	}
}
