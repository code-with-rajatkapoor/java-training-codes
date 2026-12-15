import java.util.*;
class Test{
public static void main (String[]ar){
Scanner s = new Scanner(System.in);
System.out.println ("Enter your english marks");
int a = s.nextInt();
System.out.println("Enter your hindi marks");
int b = s.nextInt();
System.out.println("Enter your maths marks");
int c = s.nextInt();
System.out.println("Enter your science marks");
int d = s.nextInt();
System.out.println("Enter your computer marks");
int e = s.nextInt();
int avg;
avg=(a+b+c+d+e)/5;
if (avg<20)
{
System.out.println("F");
}

else if (avg<35)
{
System.out.println("E");
}

else if (avg<45)
{
System.out.println("D");
}

 else if (avg<60)
{
System.out.println("C");
}

 else if (avg<85)
{
System.out.println("B");
}

 else if(avg<=100)
{
System.out.println("A");
}

}
}
