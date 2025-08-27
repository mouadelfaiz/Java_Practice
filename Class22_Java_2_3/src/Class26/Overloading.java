package Class26;

public class Overloading {

	public static void main(String[] args) {
		
		Overloading OB = new Overloading();
		
	}
	
	public Overloading () {
		System.out.println("constructor A");
	}
	
	public Overloading (int x) {
		System.out.println("constructor B");
	}
	
	public Overloading (int y, int z) {
		System.out.println("constructor C");
	}
	
	public Overloading (String a) {
		System.out.println("constructor D");
	}
	
	public Overloading (String y, String x) {
		System.out.println("constructor E");
	}
	
	public Overloading (int x,String b) {
		System.out.println("constructor F");
	}
 
}
