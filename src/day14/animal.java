package day14;

class GP1{
	
	String name = "reptile";
	
}
class Parents extends GP1{
	
	
	void Demo() {
		 System.out.println("name:- "+name);
		 
	}
}

public class animal extends Parents {
	
	String s = "Dog";
	void Demo1()
	{
		 System.out.println("s:-"+s);
		 
	}

	public static void main(String[]arg ) {
 animal obj = new animal();
 obj.Demo1();
 obj. Demo();
 
}

}