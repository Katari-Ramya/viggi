package two_D_array;

import java.util.Scanner;

public class rowLargest_scanner {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[3][3];

        // Input elements from user
        for (int i = 0; i < a.length; i++) {
            System.out.println("Enter 3 elements for row " + (i + 1) + ":");
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Find and print the largest element in each row
        for (int i = 0; i < a.length; i++) {
            int max = a[i][0];
            for (int j = 1; j < a[i].length; j++) {
                if (a[i][j] > max) {
                    max = a[i][j];
                }
            }
            System.out.println("Largest element in row " + (i + 1) + ": " + max);
        }
    }
}
