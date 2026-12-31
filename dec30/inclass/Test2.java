// Method local Inner class
class Test2
{
   public void payment()
	{

	  class UPI
		{
		 public void pay()
			{
		System.out.println("UPI Payment Successfull");		
			}		
		}  
	  class NEFT
		{
		 public void pay()
			{
		System.out.println("NEFT Payment Successfull");		
			}		
		
		}  

	  class RTGS
		{

		 public void pay()
			{
		System.out.println("RTGS Payment Successfull");		
			}		
		
		}  

		new UPI().pay();		
		new NEFT().pay();		
		new RTGS().pay();		
	
	}

public static void main(String []ar)
	{
	new Test2().payment();
	
	}   
}




