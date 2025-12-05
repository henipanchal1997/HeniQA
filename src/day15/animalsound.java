package day15;

class animal{
	void B()
	{
		System.out.println("The animal makes sound");
	}
}
class dog extends animal {
	void B()
	{
		super.B();
		System.out.println("dog say =bow- wow");
	
	}
}
	class animalsound extends dog{
	
	void B()
	{
		super.B();
		System.out.println("cat say = meow-meow");
	}
	public static void main(String[] arg) {
		
		animalsound obj = new animalsound();
		obj. B();
	}
	}
