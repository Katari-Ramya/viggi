package Array_progs;

class prime_array {
    public static void main(String[] args) {
        int[] a = {12, 3, 5, 7, 10, 13, 17, 20};
        
        for (int i = 0; i < a.length; i++) {
            int count = 0;  // Reset count for each number

            if (a[i] > 1) {
                for (int j = 2; j < a[i]; j++) {
                    if (a[i] % j == 0) {
                        count++;
                        break;
                    }
                }

                if (count == 0) {
                
                    System.out.print(a[i] + " ");
                }
            }
        }
    }
}
