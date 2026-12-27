import java.io.*;
class Test3
{
  public void div()  throws ArithmeticException
	{
	try
	{
	System.out.println("Result ="+ (10/0));
	}
	catch(ArithmeticException ae)
	{
	throw ae;	
	}
	}

  public static void main(String []ar)  throws IOException 
	{

InputStreamReader isr = new InputStreamReader(System.in);
BufferedReader br = new BufferedReader(isr);
	System.out.println("Enter Name");
	String name = br.readLine();    // checked Exception
	System.out.println(" Name:  "+name);
	try
	{
	new Test3().div();	
	}
	catch(Exception e)
	{

	}
	}
}