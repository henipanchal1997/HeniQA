package day14;                                  //PolyMorphism - overloading Method//

public class PolyPractice {

  void A ()
  {
	System.out.println();  
  }
  void A (int a)
  {
		System.out.println(a);  
  }
	void A(String a, int b)
	{
		System.out.println(a);
		System.out.println(b);
	}
	void A(String a, boolean b)
	{
		System.out.println(a);
		System.out.println(b);
	}
	
	public static void main(String[] args) {
		PolyPractice obj = new PolyPractice();
		obj.A();
		obj.A(10);
		obj.A("Heni",10);
		obj.A("Freys",false);
             
	}

}
