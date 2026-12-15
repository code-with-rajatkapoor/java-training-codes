import java.util.*;
class Test2
{
   public static void main(String []ar)
	{
	//Operators  , Incre / Decre  (POST , PRE)
	/*
	int x= 5;
	int y = x++;
	System.out.println("After POST INCRE x= "+ x);   //6
	System.out.println("After POST INCRE y= "+ y);  //5
	int p = ++x;     //x= 7 , p= 7
	System.out.println("After PRE INCRE  x= "+ x);
	System.out.println("After PRE INCRE  p= "+ p);
	*/

	/*
	int x= 5;
	int y= 6;
	int z = x++ + y++ + ++x + ++y + x + y;
	  5  + 6 + +     7 +     8  + 7 + 8	 
	System.out.println("z = "+ z);   //31 , 35 , 34 , 37 , 41 , 44
	*/
	
	/*
	int x= 10;
	int y= 20;
	
	y  =  ( x * y) / (x= y);
	System.out.println("x = "+ x);
	System.out.println("y = "+ y);
	*/
	/*
	  int x = 5;
                     int y= 2;
		int z = x / y;
		System.out.println("z = "+ z);
	*/
	// Relational - < , > ,<= , >=  , == , != 
	// conditional Statements  = if , else  , if,  else if ,..., else , Nested if
 	Scanner s  = new Scanner(System.in);

/*

// Simple  if Example 
System.out.println("Please Enter a Number :  ");
int x = s.nextInt();
System.out.println("Please Enter a new Number :  ");
int y = s.nextInt();
if(x < y)
{
  System.out.println(x + " is Less Than " + y);
  System.out.println("Tested");
}
else
  System.out.println(x + " is Greater Than " + y);
*/

// Multiple if Example 
/*
System.out.println("Please enter your code: ");
String code  =  s.next();
if(code .equals("c001"))
{
System.out.println("Valid user : "+ code);
}
else if(code .equals("c002"))
{
System.out.println("Valid user : "+ code);
}
else if(code .equals("c003"))
{
System.out.println("Valid user : "+ code);
}
else
{
System.out.println("InValid user : "+ code + "  Please Try Again !....");
}
*/

/*
System.out.println("Please Enter Your Email Id : ");
String email = s.next();
if(email.equals("info@gmail.com"))
{
   System.out.println("Please Enter Your Password : ");
   String password = s.next();
	if(password.equals("info@123"))
		{
		   System.out.println("Valid User !!..Welcome ");
		}
	else
		{
	   	   System.out.println("Incorrect Password ");
		}
	
}
else
	{
   	   System.out.println("Invalid Email ... try again...");
	}
*/








	





		
	}
}
