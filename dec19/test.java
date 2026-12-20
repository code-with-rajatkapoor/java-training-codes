import java.util.*;
class Test 
{
public static void main(String[]ar) // ask input at runtime 
{
System.out.println(ar[0]);
int []x = new int[5];
x[0]= 10;
x[1]= 20;
x[2]= 30;
x[3] = 40;
x[4] = 50;
System.out.println("length =" +x.length);  // finding length 
for (int i=0;i<5;i++)
System.out.print(x[i]+"\t");



String []str = new String[3];
System.out.println(str[0]);  // null 

String []str2 = {"Java","Python","PHP","AI","ML"};
for (int j=0;j<str2.length;j++)
System.out.print(str2[j]+"\t");




}
}