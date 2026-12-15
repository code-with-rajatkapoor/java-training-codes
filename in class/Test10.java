/*
   Inheritance  -> To Inherit Base (Parent) class Properties into Sub(Child) class.
   types -> Single  , multi-Level
*/
	
class Iphone6
{
   public void display()
	{
	System.out.println("Iphone Basic Display");
	}
}
class Iphone6s extends Iphone6        //  IS-A
{
public void sensor()
	{
	System.out.println("Proximity Sensor");
	}
}

class Iphone6e extends Iphone6s  
{
public void sensor()
	{
	System.out.println("Proximity Sensor");
	}

public void camera()
	{
	System.out.println("50MP");
	}

}

class Test
{
  public static void main(String []ar)
	{
	Iphone6 ip= new Iphone6();
		ip.display();                    // HAS-A

	Iphone6s ips= new Iphone6s();
		ips.sensor();
		ips.display();
	
	}
}