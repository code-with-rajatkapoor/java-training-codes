// try , catch,  throw , throws , finally

import java.io.*;
class Test2
{

public void div() throws IOException
	{

	
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
System.out.println("Enter Name");
String name = br.readLine();
		

	}

public void result()  throws IOException 
	{
	
	div();
	
	}

    public static void main(String []ar) throws IOException
	{
	
	new Test2().result();

	}
}