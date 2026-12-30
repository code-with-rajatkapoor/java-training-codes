class Test2 implements Runnable
{
public synchronized void run()
	{
	System.out.println(Thread.currentThread().getName() + " Entered ATM Room ");
	  for(int i=1 ; i<=3 ; i++)
		{
	System.out.println(Thread.currentThread().getName() + " Transaction  "+i + " times");
		try
		{
	   Thread.sleep(1000);
		}
		catch(Exception e)
		{
		}	
		}
	}
  public static void main(String []ar)
	{
	Test2 obj = new Test2();
	//	obj.run();
	Thread t1 = new Thread(obj);
		t1.setName("aman");				
		t1.setPriority(1);
	Thread t2 = new Thread(obj);
		t2.setName("raman");
		t2.setPriority(10);
	  t1.start();
	  t2.start();
	}
}