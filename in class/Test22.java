import java.util.*;
class Test
{
  public static void main(String []ar)
	{

	//System.out.println(ar[0]);

	/*
	int []x = new int[5];  // Array , 1-D Array
	      x[0]= 10;
	      x[1]= 20;
	      x[2]= 30;
	      x[3]= 40;
	      x[4]= 50;	
	System.out.println("Length = "+ x.length);
	for(int i= 0 ; i<x.length ; i++)
	System.out.print(x[i]+ "\t");
	*/

	String []str = new String[3];	
//	System.out.println(str[0]);          // null

/*
	String []str2= {"java", "python", "php", "AI", "ML"};
	for(int i = 0 ; i<str2.length ; i++)
	    System.out.print(str2[i] + "\t");	


*/
// 2- D Array 
	int [][]y = new int[3][3];              //6
/*
	y[0][0]= 10;
	y[0][1]= 20;
	y[0][2]= 30;

	y[1][0]= 30;
	y[1][1]= 40;
	y[1][2]= 70;

	y[2][0]= 60;
	y[2][1]= 50;
	y[2][2]= 90;

*/
	Scanner s = new Scanner(System.in);
	
	  for(int i= 0 ; i <y.length; i++)
	{
	   for(int j= 0 ; j< y[i].length; j++)
		{
		System.out.println("Enter Value at "+i + ":"+ j + " Index: ");
		y[i][j]= s.nextInt();

		}
	}
	


	
	  for(int i= 0 ; i <y.length; i++)
	{
	   for(int j= 0 ; j< y[i].length; j++)
		{
		  System.out.print(y[i][j]+ "\t");
		}
		System.out.println("");
	}
	
// Matrix Transpose
		  System.out.print("\n--------- After Matrix Transpose-------- \n");
  for(int i= 0 ; i <y.length; i++)
	{
	   for(int j= 0 ; j< y[i].length; j++)
		{
		  System.out.print(y[j][i]+ "\t");
		}
		System.out.println("");
	}
		 
	}
}