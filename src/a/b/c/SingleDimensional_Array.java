package a.b.c;

import java.util.Iterator;
import java.util.Scanner;

public class SingleDimensional_Array {

	public static void main(String[] args) {
	
	
		
	Scanner sc=new Scanner(System.in);
	int size;
	System.out.println("Enter the size of array :");
	size=sc.nextInt();
	int x[]=new int[size];
	System.out.println("Enter the Elements of array :");
	for(int i=0;i<size;i++)
	{
		x[i]=sc.nextInt();
	}
	System.out.println("values of array :");
	for(int i=0;i<size;i++)
	{
		System.out.println(x[i]);
	}
	}
}
