package Class26;

public class Encapsulation {

	public static void main(String[] args) {
		
		chilli_chicken();
		
	}
	
	private static void chilli_chicken () {
		
		String chicken = "146 g";
		String onion = "1/2 cup";
		int chilli = 10;
		String special_spices = "2 spoon";
		
		String chillichicken_dish = chicken + onion + chilli + special_spices;
		System.out.println(chillichicken_dish);
			
	}
	
	public void waiter () {
		chilli_chicken();
	}
	

}
