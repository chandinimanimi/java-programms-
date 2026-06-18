package javaprogramms;

public class Employee {
	////declaration of static variables.....
	static int companyID;
	static String companyName;

	/////declaration of instance variables.....
	int eId;
	String eName;
	String emailID;

	public static void main(String[] args) {
		///intialization of static variables.....
		companyID = 20;
		companyName = "capgemini";
		System.out.println("companyID: " + companyID);
		System.out.println("companyName: " + companyName);
		System.out.println("employeee information....");

		////intialization of instance variables....
		System.out.println("1st object infooo.....");

		Employee obj1 = new Employee();
		obj1.eId = 11;
		obj1.eName = "Chandini";
		obj1.emailID = "manimichandini@gmail.com";
		System.out.println("eId: " + obj1.eId);
		System.out.println("eName: " + obj1.eName);
		System.out.println("emailID: " + obj1.emailID);

		System.out.println("2nd object infooo.....");
		Employee obj2 = new Employee();
		obj2.eId = 12;
		obj2.eName = "Sharmila";
		obj2.emailID = "rapakasharmila@gmail.com";
		System.out.println("eId: " + obj2.eId);
		System.out.println("eName: " + obj2.eName);
		System.out.println("emailID: " + obj2.emailID);

		System.out.println("3rd object infooo.....");
		Employee obj3 = new Employee();
		obj3.eId = 13;
		obj3.eName = "Mani";
		obj3.emailID = "mani@gmail.com";
		System.out.println("eId: " + obj3.eId);
		System.out.println("eName: " + obj3.eName);
		System.out.println("emailID: " + obj3.emailID);

		companyID = 21;
		companyName = "Deloite";
		System.out.println("companyID: " + companyID);
		System.out.println("companyName: " + companyName);
		
		System.out.println("4th object infooo.....");
		
		Employee obj4 = new Employee();
		obj4.eId = 14;
		obj4.eName = "jaya shankar";
		obj4.emailID = "jayashankar@gmail.com";
		System.out.println("eId: " + obj4.eId);
		System.out.println("eName: " + obj4.eName);
		System.out.println("emailID: " + obj4.emailID);
		
		System.out.println("5th object infooo.....");
		Employee obj5 = new Employee();
		obj5.eId = 15;
		obj5.eName = "chintu";
		obj5.emailID = "chintu@gmail.com";
		System.out.println("eId: " + obj5.eId);
		System.out.println("eName: " + obj5.eName);
		System.out.println("emailID: " + obj5.emailID);
	}

}