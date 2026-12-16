class Parent
{
   public void show()
	{
	System.out.println("I am show from Parent class");
	}

}
class Child extends Parent
{
  public void show()
	{
	super.show();
	System.out.println("I am show from Child class");
	}

  public void show2()
	{
	System.out.println("I am show2 from Child class");
	}


}
class Test2
{
  public static void main(String []ar)
	{
/*
	Child c= new Child();
		c.show();

*/
// Dynamic Binding..
	Parent p = new Child();
		p.show();

		//p.show2();  // can not run
	

	}
}