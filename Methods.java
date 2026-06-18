public class Methods {

	int a = 6;
	String name = "jaya Shankar";

	static int b = 10;
	static String Name = "Chandini";

	//////Static methodss................
	public static void Method1() {
		System.out.println("Static Method 1");
		Method2();
	}

	public static void Method2() {
		System.out.println("Static Method 2");
		Method3();

	}

	public static void Method3() {
		System.out.println("Static Method 3");
		Method4();

	}

	public static void Method4() {
		System.out.println("Static Method 4");
		Method5();
	}

	public static void Method5() {
		System.out.println("Static Method 5");
	}

	/////////////instance methods............................

	void Instancemethod1() {
		System.out.println("Instance Method1");
		Instancemethod2();

	}

	void Instancemethod2() {
		System.out.println("Instance Method2");
		Instancemethod3();
	}

	void Instancemethod3() {
		System.out.println("Instance Method3");
		Instancemethod4();
	}

	void Instancemethod4() {
		System.out.println("Instance Method4");
		Instancemethod5();
	}

	void Instancemethod5() {
		System.out.println("Instance Method5");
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
