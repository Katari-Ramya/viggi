package Array_progs;

public class second_largest_number_array {
    public static void main(String[] args) {
        int[] a = {1, 5, 7, 19, 81, 64};

        int max = 0;
        int secondMax = 0;

        // First loop: find the max value
        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }

        // Second loop: find the largest value less than max
        for (int i = 0; i < a.length; i++) {
            if (a[i] > secondMax && a[i] < max) {
                secondMax = a[i];
            }
        }

        System.out.println("Largest number: " + max);
        System.out.println("Second largest number: " + secondMax);
    }
}
