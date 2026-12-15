import java.util.*;
class Test2
{
   public static void main(String []ar)
	{

	Scanner s=new Scanner(System.in);
           	System.out.println("Enter Name: ");
	String name = s.next();	
	System.out.println("Enter Age: ");
    	int age = s.nextInt();
System.out.println("Your Name is =  "+ name + " and age is = "+ age);	
	if(age>=18)
		System.out.println("You Can Vote!...");
	else
		System.out.println("You Can Not Vote!... Please try after some times");

	
}
}