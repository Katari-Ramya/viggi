package two_D_array;

public class sum_each_col {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   int[][] a = {
		            {1, 2, 3},
		            {4, 5, 6},
		            {7, 8, 9}
		        };

		        // Sum of each row
		        for (int i = 0; i < a.length; i++) {
		            int colSum = 0;
		            for (int j = 0; j < a[i].length; j++) {
		                colSum += a[j][i];
		            }
		            System.out.println("Sum of col " + (i + 1) + " = " + colSum);
		        }
		    }
	}


