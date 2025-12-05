package day20;

public class swap {
	static  int a= 10, b=20, c=0;
	
	public static void main (String args []) {        //Before swapping//
		 System.out.println(a);
		 System.out.println(b);
		
		c=a;
		a=b;
		b=c;
		
	System.out.println("a="+a);    //after Swapping//
	System.out.println("b="+b);
}
}
