package Arrayss;

public class SumOfArray {

	public static void main(String[] args) {
        int[] arr = {1, 2, 3, 43, 5};
        int sum = 0;

        for (int i =0;i<arr.length;i++) {
        	
            sum += arr[i];
        }

        System.out.println("Sum = " + sum);
        
        //int length = arr.length;
        
        double Avg = (sum) /arr.length;
        
        System.out.println("Avg = " + Avg);
    }


}
