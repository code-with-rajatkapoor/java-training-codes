class Test extends Thread
{

    public void run()    
	{
	System.out.println("Current Thread = "+ Thread.currentThread().getName());
	  for(int i=1 ; i<=5 ; i++)
		{
		  System.out.println(Thread.currentThread().getName() + "  = " + i);
		 try
		{
		  Thread.sleep(1000);
		} 
	               catch(Exception ee)
		{
		}
		}		
	}

  public static void main(String []ar) 
	{

	Test t1 = new Test();
	        t1.setName("One");
	Test t2 = new Test();
	        t2.setName("Two");
	        t1.start();			
	        t2.start();			
	}
}