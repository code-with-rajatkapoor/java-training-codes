// Annonymous inner class
abstract class College
	{
	  public abstract void fees();
	}

class A
{
   // Annonymous
College bba = new College(){ 
	 public void fees()
		{
		System.out.println("BBA Fees  50000");
		}
	};


College bca = new College(){
	public void fees()
		{
	System.out.println("BCA fees = 100000");
		}
};
}
class Test3
{


public static void main(String []ar)
	{

	A  v = new A();
	   v.bba.fees();	
	   v.bca.fees();

	}   
}




