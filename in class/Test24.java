// Jagged Array | Zig-Zag Array
import java.util.*;
class Test
{
  public static void main(String []ar)
	{
	int [][]tv = new int[3][];
	       tv[0]= new int[3];
	       tv[1]= new int[5];
	       tv[2]= new int[2];
Scanner s = new Scanner(System.in);

	  for(int i= 0  ; i< tv.length ; i++)
		{
		for(int j= 0; j< tv[i].length ; j++)
			{
		System.out.println("Enter Number at "+ i + "  : "+ j + " Index: ");
		tv[i][j]= s.nextInt();
			}	
		}	


	  for(int i= 0  ; i< tv.length ; i++)
		{
		for(int j= 0; j< tv[i].length ; j++)
			{
	System.out.print(tv[i][j]+ "\t");

			}	
	System.out.print("\n");
		}	
	}
}