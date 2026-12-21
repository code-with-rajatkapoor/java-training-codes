// 10.2.0
abstract class Fish
{
  public  void display()
	{
	}
}
class FreshWaterFish extends Fish
{
}
class SaltWaterFish extends Fish
{
}
class Tuna extends SaltWaterFish
{
   public void display()
	{
	System.out.println("Salt Water Fish - Tuna");
	}
}
class Truma extends FreshWaterFish
{
   public void display()
	{
	System.out.println("Fresh Water Fish - Truma");
	}

}

class Anyee extends SaltWaterFish
{
   public void display()
	{
	System.out.println("Salt Water Fish - Anyee");
	}

}
class Test3
{
  public static void main(String []ar)
	{
	Fish []t = new Fish[3];
	         t[0]=new Tuna();	 
	         t[1]=new Truma();
	         t[2]=new Anyee();

	for(int i= 0 ; i<3 ; i++)
	{
	  if(t[i] instanceof SaltWaterFish)
		t[i].display();	
	}



	}
}