package Array_progs;

public class first_last_char {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        String[] arr = {"apple", "banana", "carrot", "dog", "elephant"};

		        for (int i = 0; i < arr.length; i++) {
		            String str = arr[i];
		            if (str.length() >= 1) {
		                char first = str.charAt(0);
		                char last = str.charAt(str.length() - 1);
		                System.out.println("String: " + str + " -> First: " + first + ", Last: " + last);
		            }
		        }
		    }
		}


	


