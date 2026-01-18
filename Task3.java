//Find the difference between the maximum and minimum element in the array.
package ArrayChallange1301;

import java.util.Scanner;

public class Task3 {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		//take the size of the array
		System.out.print("Enter the size of the array = ");
		int size = read.nextInt();
		
		//create the array
		int arr[] = new int[size];
		
		//take the element as input
		System.out.print("Array= ");
		for(int i = 0; i < size; i++) {
			arr[i] =  read.nextInt();
		}
		
		int max = arr[0];
		int min = arr[0];
		int diff = 0;
		
		for(int i =0; i < size; i++) {
			if(arr[i] > max) {
				max = arr[i];
			}else if(arr[i] < min) {
				min = arr[i];
			}
		}
		diff = max - min;
		System.out.println("Difference between max and min = " +diff);
		
	}
}
