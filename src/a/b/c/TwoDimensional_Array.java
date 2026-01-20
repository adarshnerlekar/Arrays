package a.b.c;
import java.util.*;

public class TwoDimensional_Array {

	public static void main(String[] args)
    {
		//int x[][]= {{10,20,30,40},
			//	    {50,60,70,80}};
		//System.out.println(x[1][2]);
		/*for(int i=0;i<2;i++)//outer loop(Represent the row)
		{
			for(int j=0;j<4;j++ )//innner loop(Represent the coloumn)
			{
				System.out.print(x[i][j]+" ");
			}
			System.out.println("");
		}*/
		
		//             **---  To Use User Input --**
		
		
		Scanner sc=new Scanner(System.in);
		int row;
		int col;
		System.out.println("enter the size of row :");
		row=sc.nextInt();
		System.out.println("enter the size of col");
		col=sc.nextInt();
		int x[][]=new int[row][col];
		System.out.println("enter the element of matrix");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				x[i][j]=sc.nextInt();
			}
		}
		System.out.println("matrix element are");
		for(int i=0;i<row;i++)
		{
			for(int j=0;j<col;j++)
			{
				System.out.print(x[i][j]+" ");
			}
			System.out.println("");
		}
		
		
		
		
		
		
	}

}
