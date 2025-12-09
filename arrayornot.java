import java.util.Scanner;
public class arrayornot {
	
	    public static void main(String[] args) {

	        int[] arr = {12, 21, 11, 43}; // array
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter number to search: ");
	        int x = sc.nextInt(); // user input

	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == x) {
	                System.out.println("Found ✅");
	                return; // stop program when found
	            }
	            sc.close();
	        }

	        System.out.println("Not Found ❌"); // if loop ends → not found
	    }
	}