class Student 
{
public void show()
{
}
}


// Exception Handling
class Test 
{
public static void main(String[]ar)
{
try
{
int x=5;
int y=0;
int z=x/y;
// System.out.println(ar[0]);
Student []s = new Student[3];
s[0].show();
}
/* catch (RuntimeException re)
{
System.out.println("Problem Main:" +re);
}*/
catch(ArithmeticException e)
{
System.out.println("Problem 1:" +e);
}

catch(IndexOutOfBoundsException ex)
{
System.out.println("Problem2:" +ex);
}

catch(NullPointerException np)
{
System.out.println("Problem 3:" +np);
}

System.out.println("Continue..");

}
}