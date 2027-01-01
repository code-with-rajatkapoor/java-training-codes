import java.io.*;
import java.util.*;
class Test4
{
public static void main(String []ar) throws IOException
	{
File f = new File("vikash.txt");
if(f.exists())
{
System.out.println("File Already Exists..");
FileReader fr = new FileReader(f);
int i;
while((i=fr.read()) !=-1)
{
System.out.print((char)i);

}
fr.close();
}
else
{
f.createNewFile();
System.out.println(f.getName()+ "New Blank File Created");
FileWriter fw= new FileWriter(f);
	fw.write("This is First Line.");
	fw.write("\nThis is Second Line.");
	fw.write("\nThis is Third Line.");
	fw.close();
System.out.println("Data Wriiten into the File Successfully");
}
//System.out.println(f.isFile());
//System.out.println(f.isDirectory());
//    f.mkdir();
//System.out.println(new Date(f.lastModified()));

	}
}
