package javaprogramms;

public class Methods {

	int a = 6;
	String name = "jaya Shankar";

	static int b = 10;
	static String Name = "Chandini";

	//////Static methodss................
	public static void Method1() {
		System.out.println("Static Method 1 started");
		Method2();		
		System.out.println("Static Method 1 ended");
	}

	public static void Method2() {
		System.out.println("Static Method 2 started");
		Method3();
		System.out.println("Static Method 2 ended");

	}

	public static void Method3() {
		System.out.println("Static Method 3 started");
		Method4();
		System.out.println("Static Method 3 ended");

	}

	public static void Method4() {
		System.out.println("Static Method 4 started");
		Method5();
		System.out.println("Static Method 4 ended");
	}

	public static void Method5() {
		System.out.println("Static Method 5 started");
		System.out.println("Static Method 5 ended");
	}

	/////////////instance methods............................

	void Instancemethod1() {
		System.out.println("Instance Method1 started");
		Instancemethod2();
		System.out.println("Instance Method1 ended");

	}

	void Instancemethod2() {
		System.out.println("Instance Method2 started");
		Instancemethod3();
		System.out.println("Instance Method2 ended");
	}

	void Instancemethod3() {
		System.out.println("Instance Method3 started");
		Instancemethod4();
		System.out.println("Instance Method3 ended");
	}

	void Instancemethod4() {
		System.out.println("Instance Method4 started");
		Instancemethod5();
		System.out.println("Instance Method4 ended");
	}

	void Instancemethod5() {
		System.out.println("Instance Method5 started");
		System.out.println("Instance Method5 ended");
	}

	public static void main(String[] args) {

		Methods m = new Methods();
		System.out.println(m.a);
		System.out.println(m.name);
		System.out.println(b);
		System.out.println(Name);
		Method1();
		m.Instancemethod1();
	}

}
