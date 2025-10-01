package Arrayss;

import java.util.Arrays;

public class ArrayExp {

	public static void main(String[] args) {
		int[] rollno = new int[4];
		rollno[0] = 40;
		rollno[1] = 45;
		rollno[2] = 50;
		rollno[3] = 30;
		
		System.out.println(Arrays.toString(rollno));
		
		String[] S1 =new String[4];
		S1[0] = "Sagar";
		S1[1] = "Sam";
		S1[2] = "Takshish";
		S1[3] = "Madhu";
		
		System.out.println(Arrays.toString(S1));
/*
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
	Sc.close();*/
}


	}


