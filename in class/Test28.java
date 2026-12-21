interface csjmu{
   int x=100;
   public void admission();
   public void fees();
   public void study();
}
interface aktu{
   public void exam();
   public void result();
   public void datesheet();
}
class College
{

}

class Vsics extends College implements csjmu , aktu
{
   public void study()
	{
	}
   public void fees()
	{

	}

   public void admission()
	{
	System.out.println("Addmission Form Fees = "+ x);
	}

   public void exam()
	{
	}
   public void result()
	{

	}

   public void datesheet()
	{

	}

}

class Test
{
  public static void main(String []ar)
	{
	Vsics v = new Vsics();
		v.admission();	
	}
}