// Given an integer array and a number X, check whether X is present in the array.
 
package ArrayChallange1301;

import java.util.Scanner;

public class Task1 {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		//take the size of array
		System.out.print("Enter the size of array: ");
		int size = read.nextInt();
		
		//create the array
		int[] arr = new int[size];
		
		//read the elements of array
		System.out.print("Array = ");
		for(int i = 0; i < size; i++) {
			arr[i] = read.nextInt();
		}
		
		//search for the X number
		System.out.println("Search = ");
		int ele = read.nextInt();
		boolean found = false;
		
		for(int i = 0; i < size; i++) {
			if(ele == arr[i]) {
				found = true;
				break;
			}
		}
		if(found) {
			System.out.println("Found!");
		}else {
			System.out.println("Not Found!");
		}
	}
}
