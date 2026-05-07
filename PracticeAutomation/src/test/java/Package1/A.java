package Package1;

import org.testng.annotations.Test;


public class A {
	
	@Test(groups = "smoke")
	public void a1() {
		System.out.println("A1 Execute");
	}
	@Test(groups = "regression")
	public void a2() {
		System.out.println("A2 Execute");
	}
	@Test(groups = "regression")
	public void a3() {
		System.out.println("A3 Execute");
	}
	

}
