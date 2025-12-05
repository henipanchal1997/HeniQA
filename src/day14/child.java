package day14;

class GP{
	 int x = 10, y = 20;
	 
}

class Parent extends GP{
	  
	void Add()
	{
	 System.out.println(x+y);	
	}
	
}

public class child extends Parent{ 
	  
	void sub()
	{
	 System.out.println(x-y);	
	}
	
    public static void main(String[]arg ) {
           child obj = new child();
           obj. Add();
           obj. sub();
}


}
