package javaprogramms;

public class Test {
/////declaration of instance variables
	int eId;
	String eName;
	String eCompany;
	
/////////instance block
	{
		eId = 24;
		eName = "Chandini";
		eCompany = "capgemini";
					
		System.out.println("instance block");

		System.out.println(eId);
		System.out.println(eName);
		System.out.println(eCompany);
	}
		
////declaration of constructors
	int id;
	String name;
/////constructor blockkkk
	Test() {

		id = 10;
		name = "chandini";
	}
//////static blockkk
	static {
		System.out.println("hello jaya shankar");
	}

	static {
		System.out.println("hello chandini");
	}
	


	public static void main(String[] args) {

/////Initialization of local variables
		
		int a = 10;
		int b = 20;
		int c = a + b;
		
		String s = "jaya Shankar";
		
/////object creation for  the constructor
		Test t1 = new Test();
		System.out.println(t1.id);
		System.out.println(t1.name);
		System.out.println(a);
		System.out.println(b);
		System.out.println(s);
		System.out.println(c);
		System.out.println("instance block");
	

	}

}
