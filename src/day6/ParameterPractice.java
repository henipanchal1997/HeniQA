package day6;

public class ParameterPractice {

	public static void main(String[] args) {
		int x =3, y =5;
		A(x); 
         B(y);
         C(x);
	}
	 static void A(int x)                 //Argument pass concept//
	{
	System.out.println(x);	
		
	}
	static void  B(int y)
	 {
		 System.out.println(y);
	 }
	 static void C (int x)    // iF same type of variable used in different method then calling like this//
	{
		System.out.println(x);	
	}

}
