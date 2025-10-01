package Arrayss;

import java.util.Arrays;

public class SortAssendingOrder {

	public static void main(String[] args) {
		int[] arr = { 5, 3, 8, 1, 2, 0 };
		Arrays.sort(arr);

		System.out.print("Sorted array (Ascending): ");
		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i] + " ");
		}

	}

}