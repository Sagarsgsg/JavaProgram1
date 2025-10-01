package Arrayss;

public class SearchElement {

	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		int search = 300;
		boolean found = false;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == search) {
				found = true;
				break;
			}
		}

		if (found) {
			System.out.println(search + " found in the array.");
		} else {
			System.out.println(search + " not found in the array.");
		}
	}

}
