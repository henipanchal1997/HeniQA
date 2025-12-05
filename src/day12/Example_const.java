package day12;

class Example_const {

	 Example_const ()                      //Default constructor means dont defined in ()//
	 { 
		 int a = 19,b=15;
	   System.out.println(a>b);
		}
	 Example_const (String s)               //parameter Constructor means defind any variable in ()bracket//
	 { 
		
	  System.out.println("hello");
		}
public static void main(String args[]) {
	 
	Example_const obj = new Example_const (); 
	Example_const obj1= new Example_const("hello");                                   // classname obj = new constructer name//
	}

}
