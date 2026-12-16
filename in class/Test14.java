class Test
{

   public Test()
	{
	System.out.println("Default Constructor Loaded..");
	}
   public Test(String name)
	{
	System.out.println("Constructor Loaded.."+ name);
	}
   public Test(String name, String city)
	{
	System.out.println("Constructor Loaded.."+ name + " From " + city);
	}
public static void main(String []ar)
	{
	 Test t = new Test();
	/*
	 Test t2 = new Test("Vikash");
	 Test t3 = new Test("Vikash", "Delhi");
	*/

	}
}