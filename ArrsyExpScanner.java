package Arrayss;

import java.util.Arrays;
import java.util.Scanner;

public class ArrsyExpScanner {

	public static void main(String[] args) {

		
		//Enternig array using scanner class//
		
		Scanner Sc = new Scanner(System.in);
		System.out.println("Enter the value to declar the array: ");
		//double d1 = Sc.nextDouble();
		int[] rollno = new int[Sc.nextInt()];
		
		for(int i=0;i<rollno.length;i++)
		{
			System.out.println("Enter the value of array -->"+ i);
			rollno[i] = Sc.nextInt();
		}
		System.out.println(Arrays.toString(rollno)); 
		Sc.close();
	}
	}


