package a.b.c;

import java.util.Scanner;

public class reverse {

	public static void main(String[] args) {
		  Scanner sc = new Scanner(System.in);

	        // Take input for the size of array
		  System.out.println("Enter the Size of Array");
		     int n=sc.nextInt();
		     int[] arr=new int[n];
	       
	        // Take input for array elements
	        System.out.println("Enter " + n + " integers:");
	        for (int i = 0; i < n; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Print array in reverse order
	        System.out.println("Array in reverse order:");
	        for (int i = n - 1; i >= 0; i--) {
	            System.out.print(arr[i] + " ");
	        }

	        sc.close();
	    }
	}


