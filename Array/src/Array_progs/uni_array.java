package Array_progs;

class uni_array {
    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 2, 1, 3, 7, 5, 9, 5, 7, 6, 3, 2, 1, 9};

        for (int i = 0; i < a.length; i++) {
            boolean isUnique = true;

            for (int j = 0; j < a.length; j++) {
                if (i != j && a[i] == a[j]) {
                    isUnique = false;
                    break;
                }
            }

            if (isUnique) {
                System.out.println(a[i]);
            }
        }
    }
}
