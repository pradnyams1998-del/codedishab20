package seleniumPractical;

import org.testng.annotations.Test;

public class GroupsInTestNG {
	
	@Test(groups= {"smoke"})
	public void testA() {
		System.out.println("Test case A");
	}
	@Test(groups= {"sanity"})
	public void testB() {
		System.out.println("Test case B");
	}
	@Test(groups= {"regression"})
	public void testC() {
		System.out.println("Test case C");
	}
	@Test(groups= {"shortChecks"})
	public void testD() {
		System.out.println("Test case D");
	}
	@Test(groups= {"regression","shortChecks"})
	public void testE() {
		System.out.println("Test case E");
	}

}
