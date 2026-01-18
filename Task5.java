//Find the maximum sum of consecutive elements in the array.
package ArrayChallange1301;

import java.util.Scanner;

public class Task5 {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		//take the size of the array
		System.out.print("Enter the size of the arrray = ");
		int size = read.nextInt();
		
		//create the array
		int[] arr = new int[size];
		
		//take the element of array as input
		System.out.print("Array = ");
		for(int i = 0; i < size; i++) {
			arr[i]= read.nextInt();
		}
		
		int sumPair = arr[0] + arr[0+1];
		System.out.print("Sum of consecutive pair = ");
		for(int i = 0; i < size-1; i++) {
			if((arr[i] + arr[i+1]) > sumPair) {
				sumPair = arr[i] + arr[i+1];
				System.out.print(sumPair);
			}
		}
	}
}
