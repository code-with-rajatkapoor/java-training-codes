/*
    Override-> final
*/

class Demo
{

  public final void show()
	{
	System.out.println("Parent class Demo");
	}

  public static  void display()
	{
	System.out.println("Display from class Demo");
	}

public void show2()
	{
	System.out.println(" Show2 from Parent class Demo");
	}


}
class Test extends Demo
{

  public static void display()
	{
	System.out.println("Display from class Test");
	}

  @Override
     public void show2()
	{
	System.out.println("Show2 from Child class Test");
	} 
 public static void main(String []ar)
	{
	Demo d = new Test();
			d.show2();
			d.display();
	Test t = new Test();
	  t.show2();
	  t.display();
	}
}






