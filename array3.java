
public class array3 {

	    public static void main(String[] args) {

	        int[] arr = {12, 21, 11, 43}; // array
	        int count = 0;

	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] % 3 == 0) { // check divisible by 3
	                count++;
	            }
	        }

	        System.out.println(count); // print count
	    }
	}