package two_D_array;

public class sum_each_row {

	public static void main(String[] args) {
		        int[][] a = {
		            {1, 2, 3},
		            {4, 5, 6},
		            {7, 8, 9}
		        };

		        // Sum of each row
		        for (int i = 0; i < a.length; i++) {
		            int rowSum = 0;
		            for (int j = 0; j < a[i].length; j++) {
		                rowSum += a[i][j];
		            }
		            System.out.println("Sum of row " + (i + 1) + " = " + rowSum);
		        }
		    }
		}


	


