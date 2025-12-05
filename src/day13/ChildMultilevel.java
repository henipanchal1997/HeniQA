package day13;                                 //Multilevel Inheritance//
class GP{
			int a= 10,b=20, c=a+b, d=a-b;
}
class P1 extends GP
{
	void Demo()
	{
		System.out.println(c);
	}
}
public class ChildMultilevel extends P1 {
         
         void Demo2()
{             
    System.out.println(d); 
}
               
	public static void main(String[] args) {
		ChildMultilevel obj = new ChildMultilevel();
		obj. Demo();
        obj. Demo2();
	}

}
