// Abstraction
abstract  class Rbi
{
    protected abstract void loan();
    public abstract void interest();	
    public final void holiday()
	{
	System.out.println("Second - and Fourth Sat and All Sunday");
	}
}

class Yes extends Rbi
{

   public void loan()
	{
	System.out.println(" Home Loan Available !...");
	}


   public  void interest()
	{
	System.out.println(" Interest Rate : 7.5% ...");
	}
    public void welcome()
	{
	System.out.println("  Welcome to Yes Bank");
	}
    public void savingAccount()
	{
	}

}

class Test4
{
   public static void main(String []ar)
	{
	  Yes obj = new Yes();
	  	obj.welcome();	
	  	obj.loan();	
	  	obj.interest();	
	  	obj.holiday();	
	
	}
}