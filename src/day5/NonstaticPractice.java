package day5;

public class NonstaticPractice {
         String s = "freya";
         int a = 10, b= 20 ,c=0;
        
	public static void main(String[] args) {
		
		NonstaticPractice obj = new NonstaticPractice();
		obj.A();
		obj.B(); 
		obj.swap();                                                  //Dynamic or Non-static variable//
	}
  void A()
  {
	  System.out.println(s);
  }
  void B()
  {    
	  c = a+b;
	  System.out.println(c);
  }
  void swap ()
  {
	  int temp=0 ;
			  temp = a;
			  a=b;
			  b=temp;
			  System.out.println(a);
			  System.out.println(b);
			  
  }
}
