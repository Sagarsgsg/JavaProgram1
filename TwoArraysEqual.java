package Arrayss;

import java.util.Arrays;

public class TwoArraysEqual {

	public static void main(String[] args) {
		
	    int [] a = new int[5];
			a[0] = 13;
			a[1] = 20;
			a[2] = 25;
			a[3] = 40;
			a[4] = 56;
		
		System.out.println(Arrays.toString(a));
		
		int [] b = new int[4];
			b[0] = 130;
			b[1] = 20;
			b[2] = 25;
			b[3] = 40;
		
		System.out.println(Arrays.toString(b));
		
		boolean b1 =Arrays.equals(a, b);
		if(b1==true)
		{
			System.out.println("Two arrays are equal");
		}
		else
		{
			System.out.println("Two arrays are not equal");
		}

}

}
