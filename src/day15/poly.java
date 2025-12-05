package day15;

public class poly {

	void A()
	{
		System.out.println("heni");
	}
	void A (int a)
	{
		System.out.println(a);	
	}
	void A(int a, int b)
	{
		System.out.println(a+b);
		
	}
	void A(String a,boolean b)
	{
		System.out.println("freya");
		System.out.println(true);
	}
	
	public static void main(String[]arg ) {
		
		poly obj = new poly();
		obj.A();
		obj.A(10);
		obj.A(10,30);
		obj.A("freya", true);
	}
}
