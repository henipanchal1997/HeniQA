package day12;

public class static1 {
	
	static int x = 30, y =20;
	
	
	public static void main(String[]arg ) {
		
		Add(x,y);
	}
	static void  Add (int x , int y) 
	{
		System.out.println(x>y);
		System.out.println(x<y);
		System.out.println(x==y);
		System.out.println(x+y);
		System.out.println(x-y);
		System.out.println(x*y);
		System.out.println(x/y);
	}
}
