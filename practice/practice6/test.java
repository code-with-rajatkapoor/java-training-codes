// Array 


class Test 
{
public static void main(String[]ar)
{
int [] marks  = { 45 , 35, 65, 87 , 99 };
int sum = 0;
for (int digits:marks)
{
sum = sum + digits;
}
System.out.println("The value of sum is " + sum);
}
}


class Test2
{
public static void main(String[]ar)
{
int [] marks  = { 45 , 35, 65, 87 , 99 };
int num=45;
boolean isInArray = false;
for (int digits:marks)
{
if(num==digits){
isInArray = true;
break;
}
}
if (isInArray)
{
System.out.println("The value is present");
}
else
{
System.out.println("The value is not present");
}
}
}
