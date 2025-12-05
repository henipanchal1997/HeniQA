package day15;
class G_parent{
	void A() {
		System.out.println("G_parent");
	}
}
class parent extends G_parent{
	void A() 
	{
		super.A();
		System.out.println("parent");
	}
}

public class child2 extends parent {
	void A()
	{
		super.A();
		System.out.println("child");
	}

	
	public static void main(String[]arg ) {

	child2 obj = new child2();
	obj.A();
}
}