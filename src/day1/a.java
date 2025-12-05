package day1;

public class a {
	int a = 10 , b =20, c =0;

	public static void main(String[]args) {
		 
		a obj = new a();
		 obj.swap();
	}
	  void swap()
	 {
		c=a;
		a=b;
		b=c;
		

		
		
		System.out.println(a);
		System.out.println(b);
}
	  
}
