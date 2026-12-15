// this, super
class Parent
{
 String id="1002";                // Parent Class Variable
}

class Test extends Parent {
      private String id="1001";  // Same Class Variable
     public void setDetails()
	{
	String id= "1000";                   // Local Variable
	System.out.println(" id = "+ id);            // 1000
	System.out.println(" id = "+ this.id);            // 1001
	System.out.println(" id = "+ super.id);            // 1002
	}
   
  public static void main(String []ar)
	{
	Test obj =new Test();
		obj.setDetails();

	}
	
}