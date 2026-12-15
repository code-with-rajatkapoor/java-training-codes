class Student
{
  private int fees;
    public void setFees(int f)
	{
	 	if(f>0)
		   fees= f;
		else
		  fees= 0;
	}
    public int getFees()
	{
	  return fees;
	}
}

class Test2
{
   public static void main(String []ar)
	{
	Student john= new Student();
		
		john.setFees(500);
		System.out.println("Fees = "+ john.getFees());
	}
	
}











