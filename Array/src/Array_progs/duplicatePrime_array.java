package Array_progs;

public class duplicatePrime_array {

    public static void main(String[] args) {
        int[] a = {2, 5, 3, 3, 5, 6, 5, 7, 2, 1};

        // Marked array to track visited duplicates
        for (int i = 0; i < a.length; i++) {
            int c = 1;
            if (a[i] != 999 && isPrime(a[i])) {
                for (int j = i + 1; j < a.length; j++) {
                    if (a[i] == a[j]) {
                        c++;
                        a[j] = 999; // Mark as visited
                    }
                }
                if (c > 1) {
                    System.out.println("Duplicate Prime: " + a[i] + " -> " + c + " times");
                }
            }
        }
    }

    // Prime number checker
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= num / 2; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }
}
