//Nested class | inner class
class College
{
 static class BCA                                              // static nested class
	{
 	public void fees()
	{
	System.out.println("BCA Fees =  180000/- ");
	}
	}
    class BBA                                       // non - static nested class | Regular Inner class
	{
 	public void fees()
	{
	System.out.println("BBA Fees =  150000/- ");
	}
	}
public static void main(String []ar)
	{
	College dams = new College();
	College.BCA  bca = new College.BCA();  // static nested class object			
		 bca.fees();
College.BBA bba = new College().new BBA();
		bba.fees();
	}   
}




