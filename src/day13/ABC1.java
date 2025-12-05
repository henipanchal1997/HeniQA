package day13;

public class ABC1 {

	int a;
	ABC1(int a)
	{
		this.a=a;
	}
	void Display()
	{
		System.out.println(a);
	}
	
	public static void main(String[]args) {
		
		ABC1 obj= new ABC1(10);
		obj. Display();
	}
}
