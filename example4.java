package helloworld;

public class example4 {
	    public static void printMultiples(int arr[]) {
	        int count = 0;

	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] % 5 == 0) { // check divisible by 5
	                count++;
	            }
	        }

	        System.out.println(count); // print result
	    }

	    public static void main(String[] args) {
	        int[] arr = {10, 25, 8, 7}; // example array
	        printMultiples(arr); // calling method
	    }
	}