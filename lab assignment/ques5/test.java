import java.util.*;
class Test {
public static void main(String[]ar)
{
System.out.println("Enter a number :");
Scanner s = new Scanner(System.in);
int num = s.nextInt();
int c=0;
for (int i=2; i<=num; i++)
{
if ( num%i==0)
{
c++;
}
}
if (c==1)
{
System.out.println("The given number is prime");
}
else 
System.out.println("The given number is not prime");
}
}
