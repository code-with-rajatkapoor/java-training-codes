// Exception Handling 
class Test 
{
public static void main(String[]ar)
{
System.out.println("Hello");
try
{
System.out.println("Output"+(10/0));
}
catch(Exception ex)
{
System.out.println("Invalid Input Problem"+ex);
}
System.out.println("Continue");
}
}