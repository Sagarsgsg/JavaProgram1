package Arrayss;

import java.util.Arrays;

public class CopyArrayAtoB {
	
	public static void main(String[] args) {
		int[] rollnoA = new int[4];
		
		rollnoA[0] = 89;
		rollnoA[1] = 45;
		rollnoA[2] = 999;
		rollnoA[3] = 55;
		
		System.out.println("Array of rollnoA--> " +Arrays.toString(rollnoA));
	
		int [] rollnoB = new int[rollnoA.length];
		
		for(int i=0;i<rollnoA.length;i++)
		{
			rollnoB[i] = rollnoA[i];
		}
		System.out.println("Array of rollnoB--> "+Arrays.toString(rollnoB));
		
		  boolean b1 = Arrays.equals(rollnoA, rollnoB);
		if(b1==true)
		{
			System.out.println("Array A and B are equal");
		}
		else
			
		{
			System.out.println("Array A and B are not equal");
		}
}

}
