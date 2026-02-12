package two_D_array;

public class col_largest_ele {

	 public static void main(String[] args) {
	        int[][] a = {
	            {10, 25, 30},
	            {5, 90, 15},
	            {60, 45, 20}
	        };

	        // Loop through each row
	        for (int i = 0; i < a.length; i++) {
	            int max = 0; // Assume first element is max for that row

	            // Loop through columns of the current row
	            for (int j = 1; j < a[i].length; j++) {
	                if (a[j][i] > max) {
	                    max = a[j][i];
	                }
	            }

	            // Print the largest element of this row
	            System.out.println("Largest element in row "+ max);
	        }
	    }
}
