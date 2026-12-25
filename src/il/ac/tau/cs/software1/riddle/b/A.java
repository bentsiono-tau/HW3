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
		// The constructor B(B other, String s) is public and calls other.methodC(s),
		// which prints other.s1. The new object itself is thrown away.
		new B(b, "");
	}

	public void printA2() {
		// The static method B.foo is public and calls b.methodD(), which prints s2
		B.foo(this.b);
	}

	public static void printA3(A a) {
		// a.b is private to A, but we are inside A, so we may read it.
		// methodB prints this.s3 and ignores its argument.
		a.b.methodB(null);
	}
	
}
