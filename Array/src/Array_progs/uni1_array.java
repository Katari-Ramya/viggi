package Array_progs;

class uni1_array {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 2, 1, 3, 7, 5, 9, 5, 7, 6, 3, 2, 1, 9};

        for (int i = 0; i < a.length; i++) {
            if (a[i] == -999) continue; // Skip already marked

            int count = 1;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    count++;
                    a[j] = -999; // Mark duplicate
                }
            }

            if (count == 1) {
                System.out.println(a[i]);
            }

            a[i] = -999; // Mark current element as processed
        }
    }
}
