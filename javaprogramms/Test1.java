package javaprogramms;

class A {
	C c;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("started");
	}

}

class B {

	B b;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("ended");
	}

}
class C {
	A a;
	@Override
	protected void finalize() throws Throwable {
		System.out.println("stopped");
	}
}

public class Test1 {

	public static void main(String[] args) {
		System.out.println("method Started");

		A obj1 = new A();
		B obj2 = new B();
		C obj3 = new C();
		
		obj1.c = obj3;
		obj2.b = obj2;
		obj3.a = obj1;
		
		obj1 = null;
		obj2 = null;
		obj3 = null;
		System.gc();

	}

}
