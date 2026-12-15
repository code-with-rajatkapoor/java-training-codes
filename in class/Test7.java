
// Variable 
class Test2
{
              static int y= 20;   // static variable  | class variable
              int z = 30;  // non-static variable | Instance Variable
	
	public void show()
	{
	System.out.println("y = "+y);
	System.out.println("z = "+z);
	}
	
   public static void main(String []ar)
	{
	Test2 t =new Test2();
		t.show();
	int y=200;
	System.out.println("y = "+y);
	System.out.println("y = "+Test2.y);


	/*
	  int x = 10;     // local variable    // stack
	 System.out.println("x = "+x);
	

	Test2 obj;              //obj -> reference variable
	 obj = new Test2();    // Heap  // obj is an object  , new Test2() => instance
	
	Test2 obj2  = new Test2();
	
	obj.z= 100;
	 System.out.println("z = "+obj.z);
	 System.out.println("z = "+obj2.z);
	*/
	}
}