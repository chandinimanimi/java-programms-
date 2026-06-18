package javaprogramms;
   
public class Garbagecollections {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("called");
	}
	void chandini() {
	    Garbagecollections g1 = new Garbagecollections();
	    System.out.println(g1);
	    System.out.println("hello");
	    
	}
	
	void chintu() {
		System.out.println("welcome");
		
	}

	public static void main(String[] args) {
		System.out.println("Garbage Collections");
		

		Garbagecollections g1 = new Garbagecollections();//obj1---->obj2
		Garbagecollections g2 = new Garbagecollections();//obj2
		Garbagecollections g3 = new Garbagecollections();//obj3
		
////// nullifying the object****************************
       new Garbagecollections();
		g1=g2;		
	
		System.gc();

		
		System.out.println(g1);
		System.out.println(g2);
		System.out.println(g3);
		g1.chandini();
		
	
	}

}
