package il.ac.tau.cs.software1.riddle.b;

/**
 * Question 8: complete the code of printA, printA2 and printA3,
 * without changing B and C.
 */
public class A {

	private B b;

	public A(B b) {
		this.b = b;
	}

	public static void printA(B b) {
		//this builder calls a private method in b
		//the private method prints the first string (argument)
		new B(b, "");
	}

	public void printA2() {
		//foo is a public static func in b that calls a private func
		//the private func prints the second string (argument)
		B.foo(this.b);
	}

	public static void printA3(A a) {
		//becuase this method is inside A class:
		//we can call the private b field of a
		//methodB prints the third string (argument)
		a.b.methodB(a.b);
	}
	
}
