package Array_progs;

public class zigzag2 {

	public static void main(String[] args) {
		int[] a = {1, 2, 3, 4, 5};
		int[] b = {6, 7, 8, 9, 10, 11, 12};
		int i = 0, j = 0, k = 0;
		int[] c = new int[a.length + b.length];

		// Alternating insertion
		while (i < a.length && j < b.length) {
			c[k++] = a[i++];
			c[k++] = b[j++];
		}

		// If elements remain in a[]
		while (i < a.length) {
			c[k++] = a[i++];
		}

		// If elements remain in b[]
		while (j < b.length) {
			c[k++] = b[j++];
		}

		// Print merged array
		for (int x : c) {
			System.out.print(x + " ");
		}
	}
}
