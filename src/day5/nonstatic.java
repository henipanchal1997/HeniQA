package day5;

public class nonstatic {

	int a= 10;int b= 20;	
    
	public static void main(String[]arg ) {
		//classname objname = new classname();
		//objname.methodname();
		//dynamic calling
    	nonstatic obj = new nonstatic();
		obj .add();
		
	}

	void add()
	{
		System.out.println(a);
		System.out.println(b);
		System.out.println(a+b);
	}
	
	
}

