//Replace all negative elements in the array with 0 and print the updated array.
package ArrayChallange1301;

import java.util.Scanner;

public class Task4 {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		//take the size of the array
		System.out.print("Enter the size of the array = ");
		int size = read.nextInt();
		
		//cteate the array
		int[] arr = new int[size];
		
		//take element as input
		System.out.print("Array= ");
		for(int i = 0; i < size; i++) {
			arr[i] = read.nextInt();
		}
		
		System.out.print("Updated array= ");
		for(int i = 0; i < size; i++) {
			if(arr[i] < 0) {
				arr[i] = 0;
			}
			System.out.print(arr[i]+ " ");
		}
	}
}
