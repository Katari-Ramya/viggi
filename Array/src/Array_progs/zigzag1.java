package Array_progs;

//package Array_progs;

public class zigzag1 {

	public static void main(String[] args) {
		int[] a = {1, 2, 3, 4, 5};
		int[] b = {6, 7, 8, 9, 10, 11, 12};
		int[] c = new int[a.length + b.length];

		int i = 0, j = 0;

		for (int k = 0; k < c.length; k++) {
			// Even index → take from array a (if available)
			if ((k % 2 == 0 && i < a.length) || j >= b.length) {
				c[k] = a[i++];
			}
			// Odd index → take from array b (if available)
			else if (j < b.length) {
				c[k] = b[j++];
			}
		}

		// Print result
		for (int val : c) {
			System.out.print(val + " ");
		}
	}
}
