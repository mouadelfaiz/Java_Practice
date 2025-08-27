package Class24_Java;

public class Multi_dime_arrays {

	public static void main(String[] args) {
		String x[][] = new String [2][3];
		x[0][0] = "X[0] Y[0]"; 
		x[0][1] = "X[0] Y[1]";
		x[1][0] = "X[1] Y[0]";
		x[0][2] = "X[0] Y[2]";
		x[1][2] = "X[1] Y[2]";
		x[1][1] = "X[1] Y[1]";
//		System.out.println(x[1][1]);
		
		
		for (int row = 0; row < x.length; row++) {
			
			for (int column = 0; column < x[0].length; column++) {
				System.out.println(x[row][column]);
			}
		}
		
	}

}
