class Test2 extends Thread
{

    public void run()    
	{
	int j= 0;
	  for(int i=0 ; i<=60 ; i++)
		{
		if(i>59)
		{
		 j++;
		  i=0;
		}
	     	System.out.print(j+" : "+ i+ "\r");
		try
		{
		 Thread.sleep(500);
		}
		catch(Exception ee)
		{

		}
	
		}		
	}

  public static void main(String []ar) 
	{
	  Test2 t = new Test2();
		t.start();	         
	}
}