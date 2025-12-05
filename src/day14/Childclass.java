package day14;

class P {
	void Demo() {
		System.out.println("parent");
	}
}

public class Childclass extends P {

	void Demo1() {
		System.out.println("CHILD");
	}

	public static void main(String[] arg) {
		Childclass obj = new Childclass();
		obj.Demo();
		obj.Demo1();
		
		
		Chrome
	}

}
