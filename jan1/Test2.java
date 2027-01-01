import java.io.*;
class Test2
{
public static void main(String []ar) throws IOException
	{






File f = new File("C:\\Users\\VIKAS\\Desktop\\wtpjava\\dec31\\Test.java");
System.out.println(f);
System.out.println(f.getName());

if(f.exists())
{
System.out.println("File Exists");
//  if(f.canWrite())
  if(f.isHidden())
	{
	System.out.println("Yes!.. .");
	}
    else
	{
	System.out.println("No..!..");
	}
}
else
{
System.out.println("File Not Exists");
}



/*
BufferedReader br = new BufferedReader(new FileReader("Test.java"));
	String line;
	while((line=br.readLine())!=null)
	{
	System.out.println(line);
	}
	br.close();

*/

/*
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	System.out.println("Enter Name");
	          String name = br.readLine();
	System.out.println("Enter Age");
	         int age = Integer.parseInt(br.readLine());
		System.out.println("Name  = "+name);
		System.out.println("Age  = "+age);
	

*/

	}
}
