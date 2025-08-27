package Class26;

public class Global_Locals_variables {
	
        int x = 10; // Global Variable can be static

	    public static void main(String[] args) {
		
		Global_Locals_variables greenob = new Global_Locals_variables();
		
		greenob.x = 20;
		System.out.println("From green object: " + greenob.x);
		
		Global_Locals_variables yellowob = new Global_Locals_variables();
		System.out.println("From yellow object: " + yellowob.x);
		
		
	}
	
	public void ns1() {
		
		int y = 20; // Local Variable can't be static
		int z = 30;
	}

}
