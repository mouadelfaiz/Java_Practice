package Class24_Java;

public class CallingMethods {

	public static void main(String[] args) {
		C();
	}
	
  //--------------------------------------
	
	public static void A() {
		System.out.println("Hi I'm A");
		
	}
	
	public static void B() {
		System.out.println("Hi I'm B");
		A();
	}
	
	public static void C() {
		System.out.println("Hi I'm C");
		B();
		
	}
	

}
