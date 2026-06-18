package javaprogramms;

public class Method {
	
	 static Method m = new Method();
	 
	
	static void m1() {
		System.out.println("static method 1");
		m2();

	}

	static void m2() {
		System.out.println("static method 2");
		m.M1();

	}

	void M1() {
		System.out.println("instance method 1");
		M2();

	}

	void M2() {
		System.out.println("instance method 2");
		

	}

	public static void main(String[] args) {
		m1();
		

	}

}
