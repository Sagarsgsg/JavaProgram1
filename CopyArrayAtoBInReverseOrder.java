package Arrayss;

import java.util.Arrays;

public class CopyArrayAtoBInReverseOrder {

	public static void main(String[] args) {
		
		int [] rollnoA = new int[4];
		rollnoA[0] = 89;
		rollnoA[1] = 45;
		rollnoA[2] = 99;
		rollnoA[3] = 55;
		
		System.out.println("Array of rollnoA--> " +Arrays.toString(rollnoA));
		
		int [] rollnoB = new int[rollnoA.length];
		
		for(int i=0,j=rollnoA.length-1;i<rollnoA.length;i++,j--)
			
		{
			rollnoB[j] = rollnoA[i];
		}

		System.out.println("Array of rollnoA--> " +Arrays.toString(rollnoB));
	}
}
