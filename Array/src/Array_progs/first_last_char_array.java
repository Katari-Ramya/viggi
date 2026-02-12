package Array_progs;

public class first_last_char_array {

	

		    public static void main(String[] args) {
		        String[] arr = {"apple", "banana", "carrot", "dog", "elephant"};

		        for (String str : arr) {
		            if (str.length() >= 1) {
		                System.out.println("First: " + str.charAt(0) + ", Last: " + str.charAt(str.length() - 1));
		            }
		        }
		    }
		}


	


