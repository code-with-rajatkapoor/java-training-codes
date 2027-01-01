import java.io.*;
class Test3
{
public static void main(String []ar) throws IOException
	{
File f = new File("abc.txt");
	if(f.exists())
	{
	System.out.println("Exists");
	f.delete();
	System.out.println("File Deleted");
	}
	else
	{
	System.out.println("Not Exists");
	f.createNewFile();
	System.out.println("New File Created!..");
	}
	}
}
