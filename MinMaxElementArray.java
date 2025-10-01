package Arrayss;

public class MinMaxElementArray {


	    public static void main(String[] args) {
	        int[] arr = {10, 4, 7, 11, 9};

	        int min = arr[0];  // Assume first element is min
	        int max = arr[0];  // Assume first element is max

	        for (int i = 1; i < arr.length; i++) { // Start from index 1
	            if (arr[i] < min) {  // If current element is smaller than min
	                min = arr[i];   // Update min
	            }
	            if (arr[i] > max) {  // If current element is larger than max
	                max = arr[i];   // Update max
	            }
	        }

	        System.out.println("Min = " + min);
	        System.out.println("Max = " + max);
	    }
	

}
