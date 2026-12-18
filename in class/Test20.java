class Test3
{
public Test3()
	{
	   System.out.println("Default Constructor");
	}

public Test3(String str)
	{

	   System.out.println("Constructor: "+ str);
	}

     {	
	  for(int i =1; i<=5 ; i++)
	     System.out.print(i+ "\t");

    }
  static 
     {
        System.out.println("Static Block");
     }
  public static void main(String []ar)
	{
	System.out.println("In - Main Method");	
	Test3 t = new Test3("VSPS");
	}
}