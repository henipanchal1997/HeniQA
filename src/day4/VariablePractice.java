package day4;

public class VariablePractice {
       static int b = 20;                //Global variable- inside class body but outside method body//
	       static   String s = "Heni";
	public static void main (String args[]) {
		 int a = 10;                          //local variable- inside method body//
		 System.out.println(a);
		  Add();                                 // Calling User-defined method through static keyword//
	}
	
	
	static void Add()
	{
		System.out.println(b);
		System.out.println(s);
		
	}
}
