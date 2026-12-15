/*
Polymorphism
	1. Compile Time (Overloading, Static Binding , Early Binding)
	     1. Method Overloading
	     2. Constructor Overloading
	     3. Operator Overloading

	 Rules-) 3 Rules

	     1.  No. of Parameters
		ex. sum(int , int) , sum(int , int  , int)
	     2.  Types. of Parameters
		ex. sum(int , int) , sum(double , double)
	     3.  Sequence. of Parameters
		ex. sum(int ,double) , sum(double , int)
                       
	2. Run Time (Overriding , Dynamic Binding , Late Binding)
*/

class Test2
{
/*
  public void sum(int x, int y)
	{
	System.out.println("Addition 1 = "+(x+y));
	}
*/
 public void sum(int x, int y , int z)
	{
	System.out.println("Addition 2  = "+(x+y+z));
	}

 public void sum(float x, float y)
	{
	System.out.println(" Float Addition 6  = "+(x+y));
	}


 public void sum(long x, long y)
	{
	System.out.println(" Long Addition 7  = "+(x+y));
	}



 public void sum(double x, double y)
	{
	System.out.println(" Double Addition 9  = "+(x+y));
	}

 public void sum(int x, double y)

	{
	System.out.println("Addition 4  = "+(x+y));
	}


 public void sum(double x, int y)
	{
	System.out.println("Addition 5  = "+(x+y));
	}


 public static void main(String []ar)
	{
	  Test2 obj = new Test2();
		obj.sum(10,20);
	}


}



