package il.ac.tau.cs.software1.riddle.a;

/**
 * Question 7: change only the code inside printA().
 */
public class A {
	
	private B b;
	
	public A(B b) {
		this.b = b;
	}

	public void printA() {
		System.out.println("A1");
		int i = this.b.getIPlus() - 1; //becuase getIPlus returns i + 1
		System.out.println(i);
		System.out.println("A2");
	}
}
