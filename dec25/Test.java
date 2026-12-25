// try , catch, ExceptionChaining
class Employee 
{
   public void show()
	{
	}
}
class Test
{
    public static void main(String []ar)
	{
	 try
	  {
	   int x= 5;
	   int y= 2;
	  int z = x/y;
	//System.out.println(ar[0]);
	Employee []emp = new Employee[3];
		emp[0].show();

	
	  }
	catch(ArithmeticException e)
	  {
		System.out.println("Problem 1: "+e);	
	  }

	

	catch(IndexOutOfBoundsException ex)
	{
		System.out.println("Problem 2: "+ex);	
	}

	catch(NullPointerException np)
	{
		System.out.println("Problem 3: "+np);	
	}

       catch(RuntimeException ee)
	{
		System.out.println("Problem 4: "+ee);	
	}	
	System.out.println("Continue...");		 
	}
}