import java.util.*;
class Practice
{
public static void main (String[]ar)
{
int sum=0;
int rem=0;
int rev=0;
System.out.println("Enter a number");
Scanner s = new Scanner(System.in);
int num = s.nextInt();
int original=num;
while (num!=0){
rem =num%10;
rev = (rev*10)+rem;
sum = sum + rem;
num=num/10;
}
System.out.println("sum of digits:"+sum);
System.out.println("reverse of digits:"+rev);
if(original==rev)
{
System.out.println("Given number is palindrome");
}
else
System.out.println("Given number is not palindrome");



}
}
class Practice2
{
public static void main(String[]ar)
{
int sum=0;
int rem=0;
System.out.println("Enter a number");
Scanner s = new Scanner(System.in);
int num = s.nextInt();
int original=num;
while (num!=0){
rem =num%10;
sum = sum + (rem*rem*rem);
num=num/10;
}
if(original==sum){
System.out.println("Given number is armstrong");
}
else 
System.out.println("Given number is not armstrong");
System.out.println(sum);

}
}

class Practice3
{
public static void main(String[]ar)
{
System.out.println("\"Java\"");
System.out.println("\'Java\'");
System.out.println("13L\\14");

}
}



class Student // this is blueprint
{
private int Fees;
public void setFees(int f)
{
if (f>0)
Fees=f;
else
Fees=0;
}
public int getFees()
{
return Fees;
}
}


class Practice4
{
public static void main(String[]ar)
{
Student raj=new Student();
raj.setFees(500);
System.out.println("Fees="+raj.getFees());
}
}


class Practice5
{
public static void main(String[]ar)
{
for(int i=1;i<=10;i++)
{
for(int j=1;j<=i;j++)
{
System.out.print("*");
}
System.out.print("\n");
}
}
}

































