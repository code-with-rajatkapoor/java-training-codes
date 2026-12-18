// Array

class Test4
{
   public static void main(String []ar)
	{
	//data-type  [Array-brackets] variable-name = new data-type[size];
	int []x;                  // Recommended  , Array Variable Declare
	    x = new int[3];   // Array Constructed

	int []y = new int[2];
 
	System.out.println(x[0]);
	System.out.println(x[1]);
	System.out.println(x[2]);
	//System.out.println(x[3]);  // ArrayIndexOutOfBoundsException

	
	}
}