import java.io.*;
class Test2
{
public static void main(String[]ar) throws IOException 
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
System.out.println("enter name:");
String name = br.readLine();
System.out.println("Enter age");
int age = Integer.parseInt(br.readLine());
System.out.println(name);
System.out.println(age);
}
}