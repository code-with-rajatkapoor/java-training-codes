import java.io.*;
class Test 
{
public static void main(String[]ar)
{
File f= new File("C:\\Users\\kapoo\\Desktop\\wtpjava\\dec31\\inclass\\Test.java");
System.out.println(f);
System.out.println(f.getName());

if(f.exists())
{
System.out.println("File Exist");
if(f.isHidden())
{
System.out.println("Yess..");
}
else
{
System.out.println("Nooo..");
}
}
else
{
System.out.println("File NOT EXists");
}
}
}
