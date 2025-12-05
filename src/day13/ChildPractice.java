package day13;
//Inheritance concept//
class P{                           // base or super class//

void A()
{
	System.out.println("Parent");                         //Single level inheritance//
}
void B()
{
	System.out.println("Child");
}
}
public class ChildPractice extends P {                    // drived or sub class//

	public static void main(String[] args) {
		ChildPractice obj = new ChildPractice();                    // Userdefined method used//
		obj.A();
		obj.B();

	}

}
