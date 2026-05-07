package Package1;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(Utilities.ListenerUtility.class)
public class B {
	
	@Test(groups = "smoke")
	public void b1() {
		System.out.println("B1 Execute");
		Assert.fail();
		//Assert.assertEquals("ABC", "ACD");
	}
	@Test(groups = "regression")
	public void b2() {
		System.out.println("B2 Execute");
	}
	@Test(groups = "regression")
	public void b3() {
		System.out.println("B3 Execute");
	}

}
