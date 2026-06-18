package javaprogramms;

public class Sharmilaa {
	public static void method1() {
		System.out.println("m1");
		method2();
	}

	public static void method2() {
		System.out.println("m2");
		method3();
	}

	public static void method3() {
		System.out.println("m3");
		
	

	}

	void instmethod1() {
		System.out.println("instance method1");
		instmethod2();

	}

	void instmethod2() {
		System.out.println("instance method2");
		instmethod3();
	}

	void instmethod3() {
		System.out.println("instance method3");
	}

	public static void main(String[] args) {
	
		
		Sharmilaa m1 = new Sharmilaa();
		method1();
		m1.instmethod1();

	}

}
