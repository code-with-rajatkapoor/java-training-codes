/* Run Time (overriding)  */

class Phone
{
   public void dial(long num)
	{
	System.out.println("Calling: "+ num);
	}
   public void sms(long to, String msg)
	{
	System.out.println("Sending sms  to "+ to + " Message: "+ msg);
	}

}

class SamsungS23 extends Phone
{
    public void camera()
	{
	System.out.println("20 MP front Camera 50 MP Rear Camera ");
	}
   public void battery()
	{

 System.out.println(" 4000maH Battery");
	}

}

class SamsungS24 extends SamsungS23
{
  @Override
    public void camera()
	{
	System.out.println("40 MP front Camera 90 MP Rear Camera ");
	}

  @Override
   public void battery()
	{
	System.out.println(" 6000maH Battery");
	}

   public void sensor()
	{
	System.out.println("Proximity Sensor Available");
	}


}

class Test
{
  public static void main(String []ar)
	{
System.out.println("--------------------------------Nokia Phone-------------------------");

	  Phone nokia = new Phone();
		nokia.dial(9451392278L);
		nokia.sms(9451392278L , "Hello");

System.out.println("--------------------------------Samsung S23-------------------------");
	SamsungS23 s23= new SamsungS23();
			s23.dial(9569857198L);
			s23.sms(9569857198L, "Welcome");
			s23.camera();
			s23.battery();

System.out.println("--------------------------------Samsung S24-------------------------");
	SamsungS24 s24= new SamsungS24();
			s24.dial(9569857198L);
			s24.sms(9569857198L, "Welcome");
			s24.camera();
			s24.battery();
			s24.sensor();


	}
}