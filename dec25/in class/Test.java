class LowBalance extends Exception
{
  private double bal;
       public LowBalance(String msg,  double bal)
	{
	super(msg);
	this.bal = bal;
	}
        public double getBal()
	{
	return bal;
	}      
}
class Bank
{
private double balance;
    public Bank(double balance)
	{
	this.balance= balance;
	}
     public void withdraw(double amount) throws LowBalance
	{
	   if(amount > balance)
		{
		throw new LowBalance("Can not withdraw: "+ amount+ " from balance: "+ balance ,  amount-balance);
		}
                    balance =  balance-amount;
	}

}






class Test
{

  public static void main(String []ar)
	{
	Bank pnb = new Bank(1500.00);
	try
	{
	pnb.withdraw(800.00);
	pnb.withdraw(1000.00);
	}
	catch(LowBalance ex)
	{
	System.out.println(ex.getMessage());
	System.out.println("Short by: "+ex.getBal());
	}
	}



}