//Find the second largest distinct element in the array
package ArrayChallange1301;

import java.util.Scanner;

public class Task2 {
	public static void main(String args[]) {
		Scanner read = new Scanner(System.in);
		
		//take size as input
		System.out.print("Enter the size of array= ");
		int size = read.nextInt();
		
		//create an array
		int arr[] = new int[size];
		
		//take elements of array
		System.out.print("Array = ");
		for(int i =0; i < size; i++) {
			arr[i] = read.nextInt();
		}
		
		int large = arr[0];
		int secLarge = arr[0];
		
		for(int i = 0; i < size; i++) {
			if(arr[i] > large) {
				secLarge = large;
				large = arr[i];
			}else if(arr[i] < large && arr[i] > secLarge){
				secLarge = arr[i];
			}
		}
		System.out.println(secLarge);
	}
}
