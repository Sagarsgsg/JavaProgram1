package Arrayss;

public class CountEvenOdd {
	
	public static void main(String[] args) {
        int[] arr = {2, 5, 6, 7, 9, 10, 90 ,89};
        int evenCount = 0, oddCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
               
            	evenCount++;
            } 
            
            else {
                
            	oddCount++;
            }
        }

        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);
    }

}
