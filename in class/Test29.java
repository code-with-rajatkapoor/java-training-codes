// 10.2.0

interface A
{
  public void show();
}
interface B extends A
{
  public void disp();
}
class Test2 implements B
{
  public void disp()
	{
	System.out.println("B Interface");
	}
  public void show()
	{
	System.out.println("A Interface");
	}

  public static void main(String []ar)
	{
	A []ob = new A[3];
	 B obj = new Test2();
	  obj.show();
	  obj.disp();
	}
}