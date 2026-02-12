package Array_progs;

public class fibonacci_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int a = 10; // Number of Fibonacci terms
	        int[] b = new int[a]; // Create array to store Fibonacci numbers

	        // First two terms
	        b[0] = 0;
	        b[1] = 1;

	        // Generate the rest
	        for (int i = 2; i < a; i++) {
	            b[i] = b[i - 1] + b[i - 2];
	        }

	        // Print the series
	        System.out.println("Fibonacci series:");
	        for (int i = 0; i < a; i++) {
	            System.out.print(b[i] + " ");
	        }

	}

}
