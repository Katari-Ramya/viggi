package Array_progs;

import java.util.Scanner;
import java.util.Arrays;

public class nth_largestScanner {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take array size
        System.out.print("Enter the number of elements: ");
        int size = sc.nextInt();

        // Declare and input array
        int[] a = new int[size];
        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        // Input n
        System.out.print("Enter n (to find nth largest element): ");
        int n = sc.nextInt();

        // Validate n
        if (n <= 0 || n > a.length) {
            System.out.println("Invalid value of n");
            sc.close();
            return;
        }

        // Sort array in ascending order
        Arrays.sort(a);

        // Output
        System.out.println("Sorted array: " + Arrays.toString(a));
        System.out.println("The " + n + "th largest element is: " + a[a.length - n]);

        sc.close();
    }
}
