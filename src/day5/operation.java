package day5;

public class operation {
     int a =10;
     int b = 5;
     int c = 0;


   
	public static void main(String[]arg ) {
		operation obj = new operation();
		//obj.Swap();//
		obj.add();
		obj.sub();
		obj.mul();
		obj.div();
	}

	void Swap()
	{
		int temp = 0;
		 temp = a;
		 a = b;
		 b= temp;
		System.out.println(a);
		System.out.println(b);
	
	}
	
	void add()
	{ 
		c = a+b;
		System.out.println(c);
		
		
	}
	void sub()
	{ 
		d = a-b;
		System.out.println(d);
	}
     void mul()
     {
    	 e=a*b;
    	 System.out.println(e);
     }
     void div()
     {
    	 f=a/b;
    	 System.out.println(f);
    	 
     }
}


