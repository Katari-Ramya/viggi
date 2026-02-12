package Array_progs;
import java.util.Arrays;

public class bubble_sort_array {

    public static void main(String[] args) {
        int a[] = {7, 5, 19, 26, 2, 20, 4, 17};

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
            // If you want to see sorting progress step by step
            for (int j = 0; j < a.length; j++) {
                System.out.print(a[j] + " ");
            }
            System.out.println(); // line break after each pass
        }

        System.out.println("Final Sorted Array: " + Arrays.toString(a));
    }
}
