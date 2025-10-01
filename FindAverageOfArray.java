package Arrayss;

import java.util.Scanner;

public class FindAverageOfArray {

public static void main(String[] args) {
		
		Scanner Sc = new Scanner(System.in);
		
		System.out.println("Enter the length of an array");
		int[] numbers = new int[Sc.nextInt()];
		
		
		for(int i=0;i<numbers.length;i++)
		{
			System.out.println("Enter the value of array -->"+ i);
			numbers[i] = Sc.nextInt();
		}
        int sum = 0;
        int length = numbers.length;

        // Loop to calculate the sum of array elements
        for (int i = 0; i < length; i++) {
            sum =sum + numbers[i];
        }


        // Calculate average
        double average = (double) sum / length;

     
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + average);
        
        Sc.close();
	}
}
