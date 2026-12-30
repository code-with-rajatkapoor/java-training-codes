// Thread- sleep(), currentThread() , getName(), setName(), start(), run() , setPriority() , getPriority()
class Test extends Thread
{
public void run()
{
System.out.println("Thread Name = "+Thread.currentThread().getName());
for(int i=1 ; i<=5; i++)
	{
System.out.println(Thread.currentThread().getName()+ " = "+ i + " = "+   Thread.currentThread().getPriority());
  try{
   Thread.sleep(500);
     }
   catch(Exception e)
{

}

	}
}
public static void main(String []ar)
	{
	Test t1 = 	new Test();
	  t1.setPriority(10);
	  t1.setName("one");

	Test t2 = 	new Test();
	  t2.setPriority(1);
	  t2.setName("two");


	        t1.start();
	        t2.start();
	}

}